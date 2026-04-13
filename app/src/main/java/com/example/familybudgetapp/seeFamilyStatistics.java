package com.example.familybudgetapp;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter;

import java.util.ArrayList;
import java.util.List;
/**
 * Η κλάση seeFamilyStatistics διαχειρίζεται την προβολή των οικονομικών στατιστικών
 * της οικογένειας. Περιλαμβάνει την εμφάνιση του υπολοίπου του Family Account,
 * τη δημιουργία γραφήματος μηνιαίας δραστηριότητας και τη λίστα ιστορικού συναλλαγών.
 */
public class seeFamilyStatistics extends AppCompatActivity implements View.OnClickListener {

    private Member currentUser; // Χρησιμοποιούμε Protector
    private TextView tvBalance;
    private BarChart barChart;
    private RecyclerView rvHistory;
    private TransactionAdapter transactionAdapter;
    private ImageView btnNavMe, btnNavFamily, btnNavAdd, btnNavProtector, navNotifications;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.see_family_statistics);

        // Παίρνουμε τον Protector
        currentUser = DataRepository.getUser();

        // Σύνδεση UI (Πρέπει τα IDs να υπάρχουν στο see_family_statistics.xml)
        tvBalance = findViewById(R.id.tvBalance);
        barChart = findViewById(R.id.barChart);
        rvHistory = findViewById(R.id.rvHistoryPersonal);

        btnNavMe = findViewById(R.id.navMe);
        btnNavFamily = findViewById(R.id.navFamily);
        btnNavAdd = findViewById(R.id.navAdd);
        btnNavProtector = findViewById(R.id.navProtector);
        navNotifications = findViewById(R.id.navNotifications);

        // Click Listeners
        btnNavMe.setOnClickListener(this);
        btnNavFamily.setOnClickListener(this);
        btnNavAdd.setOnClickListener(this);
        btnNavProtector.setOnClickListener(this);
        navNotifications.setOnClickListener(this);

        if (currentUser != null && currentUser.currentFamily != null && currentUser.currentFamily.FamilyAccount != null) {
            // Εμφάνιση υπολοίπου του Family Account
            tvBalance.setText(currentUser.currentFamily.FamilyAccount.getBalance() + " €");

            // Λίστα Συναλλαγών (RecyclerView)
            rvHistory.setLayoutManager(new LinearLayoutManager(this));

            List<Transaction> familyTransactions = new ArrayList<>();
            if (currentUser.currentFamily.getFamilyHistory() != null) {
                for (Transaction t : currentUser.currentFamily.getFamilyHistory()) {
                    String account = t.getAccountType();
                    if (account.equals("Family Account")){
                        familyTransactions.add(t);
                    }
                }
            }

            transactionAdapter = new TransactionAdapter(familyTransactions);
            rvHistory.setAdapter(transactionAdapter);
            // Γράφημα (BarChart)
            setupBarChart();
        }

    }
    /**
     * Ρυθμίζει το BarChart υπολογίζοντας τα μηνιαία σύνολα από το ιστορικό
     * των οικογενειακών συναλλαγών, λαμβάνοντας υπόψη καταθέσεις, αναλήψεις και μεταφορές.
     */
    private void setupBarChart() {
        // Ονόματα μηνών για τον άξονα Χ
        String[] months = {"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};

        // Πίνακας 12 θέσεων για την αποθήκευση των μηνιαίων συνόλων
        float[] monthlyTotals = new float[12];

        // Υπολογισμός ποσών από το οικογενειακό ιστορικό του Protector
        if (currentUser.currentFamily.getFamilyHistory() != null) {
            for (Transaction t : currentUser.currentFamily.getFamilyHistory()) {

                // Φιλτράρισμα: Θέλουμε μόνο τις κινήσεις που επηρεάζουν τον τρεχούμενο λογαριασμό (Family Account)
                if (t.getAccountType() != null && t.getAccountType().equals("Family Account")) {

                    String monthString = Member.getMonth(t.getDate());
                    try {
                        int monthIndex = Integer.parseInt(monthString) - 1; // -1 γιατί ο πίνακας ξεκινά από το 0

                        if (monthIndex >= 0 && monthIndex < 12) {
                            // Λογική υπολογισμού:
                            // Τα Withdraw και Transfer Sender αφαιρούνται (έξοδο ή μεταφορά προς αποταμίευση)
                            // Τα Deposit και Transfer Receiver προστίθενται (έσοδο ή επιστροφή από αποταμίευση)
                            if (t.getTransactionType().equals("Withdraw") || t.getTransactionType().equals("Transfer Sender")) {
                                monthlyTotals[monthIndex] -= t.getAmount();
                            } else if (t.getTransactionType().equals("Deposit") || t.getTransactionType().equals("Transfer Receiver")) {
                                monthlyTotals[monthIndex] += t.getAmount();
                            }
                        }
                    } catch (NumberFormatException e) {
                        // Παράκαμψη σε περίπτωση λανθασμένης μορφής ημερομηνίας
                    }
                }
            }
        }

        // Δημιουργία των entries για το γράφημα
        ArrayList<BarEntry> entries = new ArrayList<>();
        for (int i = 0; i < 12; i++) {
            entries.add(new BarEntry(i, monthlyTotals[i]));
        }

        BarDataSet dataSet = new BarDataSet(entries, "Monthly Family Activity");
        dataSet.setColor(Color.parseColor("#8F53F8"));
        dataSet.setValueTextColor(Color.BLACK);
        dataSet.setValueTextSize(10f);

        BarData barData = new BarData(dataSet);
        barChart.setData(barData);

        // Ρυθμίσεις αξόνων
        XAxis xAxis = barChart.getXAxis();
        xAxis.setValueFormatter(new IndexAxisValueFormatter(months));
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setGranularity(1f);
        xAxis.setLabelCount(12);
        xAxis.setDrawGridLines(false);

        barChart.getAxisRight().setEnabled(false);
        barChart.getDescription().setEnabled(false);
        barChart.animateY(1000);
        barChart.invalidate(); // Ανανέωση του γραφήματος στην οθόνη
    }
    /**
     * Διαχειρίζεται τα γεγονότα πλοήγησης προς άλλες δραστηριότητες της εφαρμογής
     * μέσω του κεντρικού μενού.
     * @param v Το View που δέχτηκε το κλικ.
     */
    @Override
    public void onClick(View v) {
        int id = v.getId();
        Intent intent = null;

        if (id == R.id.navMe) intent = new Intent(this, personal.class);
        else if (id == R.id.navFamily) intent = new Intent(this, TheFamilyAcc.class);
        else if (id == R.id.navAdd) intent = new Intent(this, declareTransaction.class);
        else if (id == R.id.navProtector) intent = new Intent(this, ProtectorMenu.class);
        else if (id == R.id.navNotifications) intent = new Intent(this, RequestsRecieved.class);

        if (intent != null) startActivity(intent);
    }
}