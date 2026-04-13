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
 * Η κλάση seePersonalSavingStatistics είναι υπεύθυνη για την απεικόνιση
 * των στατιστικών στοιχείων του προσωπικού αποταμιευτικού λογαριασμού.
 * Περιλαμβάνει τη δημιουργία γραφήματος (BarChart) για τις μηνιαίες αποταμιεύσεις
 * και την προβολή του αναλυτικού ιστορικού κινήσεων μέσω RecyclerView.
 */
public class seePersonalSavingStatistics extends AppCompatActivity implements View.OnClickListener {

    private Member currentUser;
    private TextView tvBalance;
    private BarChart barChart;
    private RecyclerView rvHistory; // Χρησιμοποιούμε RecyclerView όπως στο XML
    private TransactionAdapter transactionAdapter;
    private ImageView btnNavMe, btnNavFamily, btnNavAdd, btnNavProtector, navNotifications;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Βεβαιώσου ότι το όνομα του layout είναι σωστό
        setContentView(R.layout.see_personal_saving_statistics);

        currentUser = DataRepository.getUser();

        // Έλεγχος αν υπάρχει χρήστης
        if (currentUser == null) {
            Toast.makeText(this, "Error: User not found", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // --- Σύνδεση με το XML ---
        tvBalance = findViewById(R.id.tvBalance);
        barChart = findViewById(R.id.barChart);
        rvHistory = findViewById(R.id.rvHistory);

        // --- 1. Ρύθμιση Λίστας (RecyclerView) ---
        if (rvHistory != null) {
            rvHistory.setLayoutManager(new LinearLayoutManager(this));

            List<Transaction> savingsTransactions = new ArrayList<>();
            if (currentUser.savingsHistory != null) {
                for (Transaction t : currentUser.savingsHistory) {
                    savingsTransactions.add(t);
                }
            }
            // Δημιουργία και σύνδεση του Adapter
            transactionAdapter = new TransactionAdapter(savingsTransactions);
            rvHistory.setAdapter(transactionAdapter);
        }

        // --- 2. Ενημέρωση Balance ---
        if (currentUser.getSavingsAccount() != null) {
            tvBalance.setText(currentUser.getSavingsAccount().getBalance() + " €");
        }

        // --- 3. Ρύθμιση Γραφήματος ---
        setupSavingBarChart();

        // --- 4. Μενού ---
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
     * Ρυθμίζει το BarChart υπολογίζοντας τα μηνιαία αθροίσματα καταθέσεων
     * και αναλήψεων από το ιστορικό αποταμιεύσεων (savingsHistory).
     */
    private void setupSavingBarChart() {
        String[] months = {"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
        float[] monthlySavings = new float[12];

        if (currentUser.savingsHistory != null) {
            for (Transaction t : currentUser.savingsHistory) {
                if (t.getTransactionType().equals("Deposit")) {
                    try {
                        // Χρήση της στατικής μεθόδου getMonth από το Member class
                        String monthStr = Member.getMonth(t.getDate());
                        int monthIdx = Integer.parseInt(monthStr) - 1;

                        if (monthIdx >= 0 && monthIdx < 12) {
                            monthlySavings[monthIdx] += t.getAmount();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }else if(t.getTransactionType().equals("Withdraw")){
                    try {
                        // Χρήση της στατικής μεθόδου getMonth από το Member class
                        String monthStr = Member.getMonth(t.getDate());
                        int monthIdx = Integer.parseInt(monthStr) - 1;

                        if (monthIdx >= 0 && monthIdx < 12) {
                            monthlySavings[monthIdx] -= t.getAmount();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }

        ArrayList<BarEntry> entries = new ArrayList<>();
        for (int i = 0; i < 12; i++) {
            entries.add(new BarEntry(i, monthlySavings[i]));
        }

        BarDataSet dataSet = new BarDataSet(entries, "Monthly Savings");
        dataSet.setColor(Color.parseColor("#8F53F8"));
        dataSet.setValueTextColor(Color.BLACK);
        dataSet.setValueTextSize(10f);

        BarData barData = new BarData(dataSet);
        barChart.setData(barData);

        XAxis xAxis = barChart.getXAxis();
        xAxis.setValueFormatter(new IndexAxisValueFormatter(months));
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setGranularity(1f);
        xAxis.setDrawGridLines(false);
        barChart.getAxisRight().setEnabled(false);
        barChart.getDescription().setEnabled(false);
        barChart.invalidate();

    }

    @Override
    public void onClick(View v) {
        int id = v.getId();
        Intent intent = null;

        if (id == R.id.navMe) {
            intent = new Intent(this, personal.class);
        } else if (id == R.id.navFamily) {
            intent = handleNavFamily();
        } else if (id == R.id.navAdd) {
            intent = new Intent(this, declareTransaction.class);
        } else if (id == R.id.navProtector) {
            intent = new Intent(this, ProtectorMenu.class);
        } else if (id == R.id.navNotifications) {
            intent = new Intent(this, RequestsRecieved.class);
        }

        if (intent != null) {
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