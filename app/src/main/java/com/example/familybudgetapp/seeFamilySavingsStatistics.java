package com.example.familybudgetapp;

import android.graphics.Color;
import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast ;

import com.example.familybudgetapp.Database.SessionManager;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter;

import java.util.ArrayList;
import java.util.List;

/**
 * Η κλάση seeFamilySavingsStatistics διαχειρίζεται την προβολή στατιστικών στοιχείων
 * για τον οικογενειακό αποταμιευτικό λογαριασμό.
 * Περιλαμβάνει τη δημιουργία ραβδογράμματος (BarChart) για τη μηνιαία αποταμίευση
 * και την προβολή του ιστορικού συναλλαγών μέσω RecyclerView.
 */
public class seeFamilySavingsStatistics extends AppCompatActivity implements View.OnClickListener{

    private Member currentUser= DataRepository.getUser();;
    private TextView  tvBalance, tvSavings;

    private BarChart barChart;

    private RecyclerView rvHistory; // Χρησιμοποιούμε RecyclerView όπως στο XML

    private TransactionAdapter transactionAdapter;

    private ImageView btnNavMe,btnNavFamily ,btnNavAdd, btnNavProtector,navNotifications; // menu buttons
    private Button btnSeeMorePersonal ,  btnSeeMorePersonalSavings; // other buttons


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Χρησιμοποιούμε το layout των στατιστικών
        setContentView(R.layout.see_personal_saving_statistics);

        // Λήψη του τρέχοντος χρήστη από το DataRepository
        currentUser = DataRepository.getUser();

        // --- Σύνδεση με το XML ---
        tvBalance = findViewById(R.id.tvBalance);
        barChart = findViewById(R.id.barChart);
        rvHistory = findViewById(R.id.rvHistory);
        // 2. ΕΛΕΓΧΟΣ ΑΣΦΑΛΕΙΑΣ: Αν ο χρήστης είναι null, σταμάτα την εκτέλεση
        if (currentUser == null) {
            Toast.makeText(this, "Σφάλμα: Δεν βρέθηκε συνδεδεμένος χρήστης", Toast.LENGTH_LONG).show();
            finish(); // Κλείνει την Activity για να μην καταρρεύσει
            return;
        }

        // 3. ΕΛΕΓΧΟΣ ΑΣΦΑΛΕΙΑΣ: Αν ο χρήστης δεν έχει οικογένεια
        if (currentUser.currentFamily == null) {
            Toast.makeText(this, "Δεν ανήκετε σε κάποια οικογένεια", Toast.LENGTH_LONG).show();
            finish();
            return;
        }
        // --- 2. Ρύθμιση Λίστας Συναλλαγών (RecyclerView) ---
        if (rvHistory != null) {
            rvHistory.setLayoutManager(new LinearLayoutManager(this));

            List<Transaction> familySavingsTransactions = new ArrayList<>();

            // Φιλτράρισμα του familyHistory για να κρατήσουμε μόνο τις συναλλαγές "Family Savings"
            if (currentUser.currentFamily.getFamilyHistory() != null) {
                for (Transaction t : currentUser.currentFamily.getFamilyHistory()) {
                    if (t.getAccountType() != null && t.getAccountType().equals("Family Savings")) {
                        familySavingsTransactions.add(t);
                    }
                }
            }

            // Δημιουργία και σύνδεση του Adapter με τη λίστα οικογενειακών αποταμιεύσεων
            transactionAdapter = new TransactionAdapter(familySavingsTransactions);
            rvHistory.setAdapter(transactionAdapter);
        }

        // --- 3. Ενημέρωση του Balance από τον Family Savings Account
        if (currentUser.currentFamily.getFamilySavingsAccount() != null) {
            tvBalance.setText(currentUser.currentFamily.getFamilySavingsAccount().getBalance() + " €");
        }

        // --- 4. Ρύθμιση Γραφήματος (BarChart) ---
        setupSavingBarChart();

        // --- 5. Ρύθμιση Μενού και Navigation ---
        btnNavMe = findViewById(R.id.navMe);
        btnNavFamily = findViewById(R.id.navFamily);
        btnNavAdd = findViewById(R.id.navAdd);
        btnNavProtector = findViewById(R.id.navProtector);
        navNotifications = findViewById(R.id.navNotifications);

        if (btnNavMe != null) btnNavMe.setOnClickListener(this);
        if (btnNavFamily != null) btnNavFamily.setOnClickListener(this);
        if (btnNavAdd != null) btnNavAdd.setOnClickListener(this);
        if (btnNavProtector != null) btnNavProtector.setOnClickListener(this);
        if (navNotifications != null) navNotifications.setOnClickListener(this);

    }
    /**
     * Ρυθμίζει και εμφανίζει το ραβδόγραμμα μηνιαίων αποταμιεύσεων.
     * Επεξεργάζεται το ιστορικό συναλλαγών της οικογένειας και υπολογίζει τα ποσά
     * ανά μήνα για τον τύπο λογαριασμού "Family Savings".
     */
    private void setupSavingBarChart() {
        String[] months = {"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
        float[] monthlySavings = new float[12];

            // 2. Χρήση του getFamilyHistory() αντί του ατομικού savingsHistory
            if (currentUser.currentFamily.getFamilyHistory() != null) {
                for (Transaction t : currentUser.currentFamily.getFamilyHistory()) {

                    // 3. Φιλτράρισμα: Μόνο συναλλαγές που αφορούν τον οικογενειακό αποταμιευτικό λογαριασμό
                    if (t.getAccountType() != null && t.getAccountType().equals("Family Savings")) {

                        String monthString = Member.getMonth(t.getDate());
                        try {
                            int monthIndex = Integer.parseInt(monthString) - 1;

                            if (monthIndex >= 0 && monthIndex < 12) {
                                // 4. Λογική υπολογισμού (Υποστήριξη και για Transfers)
                                if (t.getTransactionType().equals("Withdraw") || t.getTransactionType().equals("Transfer Sender")) {
                                    monthlySavings[monthIndex] -= t.getAmount();
                                } else if (t.getTransactionType().equals("Deposit") || t.getTransactionType().equals("Transfer Receiver")) {
                                    monthlySavings[monthIndex] += t.getAmount();
                                }
                            }
                        } catch (NumberFormatException e) {
                            // Διαχείριση λάθος μορφής ημερομηνίας
                        }
                    }
                }
            }


        // --- Η υπόλοιπη ρύθμιση του BarChart παραμένει ίδια ---
        ArrayList<BarEntry> entries = new ArrayList<>();
        for (int i = 0; i < 12; i++) {
            entries.add(new BarEntry(i, monthlySavings[i]));
        }

        BarDataSet dataSet = new BarDataSet(entries, "Family Monthly Savings");
        dataSet.setColor(Color.parseColor("#8F53F8"));
        dataSet.setValueTextColor(Color.BLACK);
        dataSet.setValueTextSize(10f);

        BarData barData = new BarData(dataSet);
        barChart.setData(barData);

        XAxis xAxis = barChart.getXAxis();
        xAxis.setValueFormatter(new IndexAxisValueFormatter(months));
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setGranularity(1f);
        xAxis.setLabelCount(12);
        xAxis.setDrawGridLines(false);

        barChart.getAxisRight().setEnabled(false);
        barChart.getDescription().setEnabled(false);
        barChart.animateY(1000);
        barChart.invalidate();
    }

    @Override
    public void onClick(View v) {
        Intent intent = null ;
        int id = v.getId();

        // menu buttons

        if ( id == R.id.navMe){
            intent = new Intent(this,personal.class);
        }else if ( id == R.id.navFamily){
            intent = handleNavFamily();
        }else if ( id == R.id.navAdd){
            // you are already here
            intent = new Intent(this,declareTransaction.class);
        }else if ( id == R.id.navProtector){
            Toast.makeText(this, "Under Construction", Toast.LENGTH_SHORT).show();
        }else if( id == R.id.navNotifications){
            Toast.makeText(this, "Under Construction", Toast.LENGTH_SHORT).show();
        }


        if ( id == R.id.btnSeeMorePersonal){
            intent = new Intent(this,seePersonalStatistics.class);

        }else if ( id == R.id.btnSeeMorePersonalSavings){
            intent = new Intent(this,seePersonalSavingStatistics.class);
        }

        if(intent != null){
            startActivity(intent);
        }


    }

    public Intent handleNavFamily(){

        if(currentUser.getFamily() != null){
            return new Intent(this, TheFamilyAcc.class);
        }else{
            return new Intent(this, NotInFamily.class);
        }
    }


}