package com.example.familybudgetapp;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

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
 * Η κλάση seePersonalStatistics διαχειρίζεται την προβολή στατιστικών στοιχείων
 * για τον προσωπικό τρεχούμενο λογαριασμό του μέλους.
 * Περιλαμβάνει τη δημιουργία δυναμικού γραφήματος (BarChart) για τη μηνιαία
 * δραστηριότητα και την προβολή του ιστορικού συναλλαγών μέσω RecyclerView.
 */
public class seePersonalStatistics extends AppCompatActivity implements View.OnClickListener {

    private Member currentUser;
    private TextView tvBalance;
    private BarChart barChart;
    private RecyclerView rvHistory;
    private TransactionAdapter transactionAdapter;
    private ImageView btnNavMe, btnNavFamily, btnNavAdd, btnNavProtector, navNotifications;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.see_personal_statistics);

        currentUser = DataRepository.getUser();

        // Σύνδεση UI
        tvBalance = findViewById(R.id.tvBalance);
        barChart = findViewById(R.id.barChart);
        rvHistory = findViewById(R.id.rvHistoryPersonal);

        // 1. Ρύθμιση RecyclerView για το ιστορικό
        rvHistory.setLayoutManager(new LinearLayoutManager(this));
        List<Transaction> personalTransactions = new ArrayList<>();
        if (currentUser == null) { return;}
        if ( currentUser.personalHistory != null) {
            for (Transaction t : currentUser.personalHistory) {
                String type = t.getTransactionType();
                if (type.equals("Deposit") || type.equals("Withdraw") || type.equals("Transfer Sender") ) {
                    personalTransactions.add(t);
                }
            }
        }
        transactionAdapter = new TransactionAdapter(personalTransactions);
        rvHistory.setAdapter(transactionAdapter);

        // 2. Ενημέρωση Balance
        if (currentUser.getPersonalAccount() != null) {
            tvBalance.setText(currentUser.getPersonalAccount().getBalance() + " €");
        }

        // 3. Αρχικοποίηση Δυναμικού BarChart
        setupDynamicBarChart();

        // Menu Buttons
        btnNavMe = findViewById(R.id.navMe);
        btnNavFamily = findViewById(R.id.navFamily);
        btnNavAdd = findViewById(R.id.navAdd);
        btnNavProtector = findViewById(R.id.navProtector);
        navNotifications = findViewById(R.id.navNotifications);
        btnNavMe.setOnClickListener(this);
        btnNavFamily.setOnClickListener(this);
        btnNavAdd.setOnClickListener(this);
        btnNavProtector.setOnClickListener(this);
        navNotifications.setOnClickListener(this);

    }
    /**
     * Υπολογίζει τα μηνιαία αθροίσματα από το προσωπικό ιστορικό και
     * ρυθμίζει τις παραμέτρους εμφάνισης του BarChart.
     */
    private void setupDynamicBarChart() {
        // Ονόματα μηνών για τον άξονα Χ
        String[] months = {"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};

        // Πίνακας 12 θέσεων που ξεκινάει από το 0 για κάθε μήνα
        float[] monthlyTotals = new float[12];

        // Υπολογισμός ποσών από το ιστορικό του χρήστη
        if (currentUser.personalHistory != null) {
            for (Transaction t : currentUser.personalHistory) {
                // Παίρνουμε τον μήνα (π.χ. "01" -> 1, "12" -> 12) χρησιμοποιώντας τη μέθοδο που έχεις στο Member.java
                String monthString = currentUser.getMonth(t.getDate());
                int monthIndex = Integer.parseInt(monthString) - 1; // -1 γιατί ο πίνακας ξεκινά από το 0

                if (monthIndex >= 0 && monthIndex < 12) {
                    // Προσθέτουμε το ποσό της συναλλαγής στον αντίστοιχο μήνα
                    if (t.getTransactionType().equals("Withdraw") ){
                        monthlyTotals[monthIndex] -= t.getAmount() ;
                    }else if ( t.getTransactionType().equals("Deposit")){
                        monthlyTotals[monthIndex] += t.getAmount();
                    }

                }
            }
        }

        // Δημιουργία των entries για το γράφημα
        ArrayList<BarEntry> entries = new ArrayList<>();
        for (int i = 0; i < 12; i++) {
            entries.add(new BarEntry(i, monthlyTotals[i]));
        }

        BarDataSet dataSet = new BarDataSet(entries, "Monthly Activity");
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
        xAxis.setLabelCount(12); // Εξασφαλίζει ότι θα φαίνονται και οι 12 μήνες
        xAxis.setDrawGridLines(false);

        barChart.getAxisRight().setEnabled(false); // Κλείνουμε τη δεξιά πλευρά για καθαρότητα
        barChart.getDescription().setEnabled(false);
        barChart.animateY(1000); // Εφέ κίνησης κατά την είσοδο
        barChart.invalidate(); // Ανανέωση γραφήματος
    }
    /**
     * Διαχειρίζεται την πλοήγηση του χρήστη προς άλλες οθόνες της εφαρμογής.
     * @param v Το View που δέχτηκε το κλικ.
     */
    @Override
    public void onClick(View v) {
        int id = v.getId();
        Intent intent = null;
        if (id == R.id.navMe) intent = new Intent(this, personal.class);
        else if (id == R.id.navFamily) intent = handleNavFamily();
        else if (id == R.id.navAdd) intent = new Intent(this, declareTransaction.class);
        else if (id == R.id.navProtector) intent = new Intent(this, ProtectorMenu.class);
        else if (id == R.id.navNotifications) intent = new Intent(this, RequestsRecieved.class);

        if (intent != null) startActivity(intent);
    }


    public Intent handleNavFamily(){

        if(currentUser.getFamily() != null){
            return new Intent(this, TheFamilyAcc.class);
        }else{
            return new Intent(this, NotInFamily.class);
        }
    }
}