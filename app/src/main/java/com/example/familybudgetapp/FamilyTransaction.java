package com.example.familybudgetapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * Η κλάση FamilyTransaction διαχειρίζεται τη διεπαφή χρήστη για τις
 * οικονομικές κινήσεις του οικογενειακού λογαριασμού.
 * Επιτρέπει στον προστάτη (protector) να εκτελεί καταθέσεις, αναλήψεις
 * και μεταφορές μεταξύ του κύριου λογαριασμού και του αποταμιευτικού λογαριασμού της οικογένειας.
 */
public class FamilyTransaction extends AppCompatActivity implements View.OnClickListener {

    private Member currentUser;
    private EditText getAmount;
    private EditText getReason;
    private TextView tvBalanceFamily;
    private TextView tvSavingsFamily;


    Member protector= DataRepository.getUser();


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_family_transaction);

        currentUser = DataRepository.getUser();

        View navMe = findViewById(R.id.navMe);
        View navAdd = findViewById(R.id.navAdd);
        View navProtector = findViewById(R.id.navProtector);
        View navFamily = findViewById(R.id.navFamily);
        View navRequests = findViewById(R.id.navNotifications);
        tvBalanceFamily = findViewById(R.id.tvBalance);
        tvSavingsFamily = findViewById(R.id.tvSavings);
        getAmount = findViewById(R.id.getAmountFamily);
        getReason = findViewById(R.id.getReasonFamily);
        View btnDeposit = findViewById(R.id.btnDepositFamily);
        View btnWithdraw = findViewById(R.id.btnWithdrawFamily);
        View btnTransferToAccount = findViewById(R.id.btnTrasnferToAccount);
        View btnTransfertoSavings = findViewById(R.id.btnTrasnferToSavings);

        if (navMe != null) navMe.setOnClickListener(this);
        if (navAdd != null) navAdd.setOnClickListener(this);
        if (navProtector != null) navProtector.setOnClickListener(this);
        if (navFamily != null) navFamily.setOnClickListener(this);
        if (navRequests != null) navRequests.setOnClickListener(this);
        if (getAmount != null) getAmount.setOnClickListener(this);
        if (getReason != null) getAmount.setOnClickListener(this);
        if (btnDeposit != null) btnDeposit.setOnClickListener(this);
        if(btnWithdraw != null) btnWithdraw.setOnClickListener(this);
        if(btnTransferToAccount != null) btnTransferToAccount.setOnClickListener(this);
        if(btnTransfertoSavings != null) btnTransfertoSavings.setOnClickListener(this);
        updateUi();
    }
    /**
     * Ενημερώνει τα στοιχεία της διεπαφής χρήστη (UI) με τα τρέχοντα υπόλοιπα
     * του οικογενειακού λογαριασμού και του λογαριασμού αποταμίευσης.
     */
    private void updateUi(){
        if(tvBalanceFamily!=null && protector.currentFamily.FamilyAccount!=null && protector.currentFamily!=null) tvBalanceFamily.setText(protector.currentFamily.FamilyAccount.getBalance()+"€");
        if(tvSavingsFamily!=null && protector.currentFamily!=null && protector.currentFamily.getFamilySavingsAccount()!=null) tvSavingsFamily.setText(protector.currentFamily.getFamilySavingsAccount().getBalance()+"€"); // i add the methode getFamilySavingsAccount() in Protector Class

    }
    /**
     * Διαχειρίζεται τα γεγονότα κλικ για όλες τις λειτουργίες της οθόνης,
     * συμπεριλαμβανομένης της πλοήγησης και της εκτέλεσης συναλλαγών.
     * @param v Το View που δέχτηκε το κλικ.
     */
    public void onClick(View v) {
        int id = v.getId();
        String reason;
        float amount;

        if (id == R.id.navMe) {
            Intent intent = new Intent(this, personal.class);
            startActivity(intent);
        } else if (id == R.id.navAdd) {
            Intent intent = new Intent(this, declareTransaction.class);
            startActivity(intent);
        } else if (id == R.id.navProtector) {
            Intent intent = new Intent(this, ProtectorMenu.class);
            startActivity(intent);
        } else if (id == R.id.navFamily) {
            Intent intent = handleNavFamily();
            startActivity(intent);
        } else if (id == R.id.navNotifications) {
            Intent intent = new Intent(this, RequestsRecieved.class);
            startActivity(intent);
        }else if (id == R.id.btnWithdrawFamily){
            reason = getReason.getText().toString();
            String amountHelper = getAmount.getText().toString();
            if(amountHelper.isEmpty()){
                Toast.makeText(this, "Fill Amount", Toast.LENGTH_SHORT).show();
                return;
            }
            if(reason.isEmpty()){
                Toast.makeText(this, "Fill Reason", Toast.LENGTH_SHORT).show();
                return;
            }
            amount = Float.parseFloat(amountHelper);
            if(protector.currentFamily.FamilyAccount.getBalance()<amount){
                Toast.makeText(this, "Inavlid Amount", Toast.LENGTH_SHORT).show();
                return;
            }
            String date = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(new Date());
            protector.newFamilyTransaction(amount, date ,reason, "Family Account", "Withdraw");
        }else if (id == R.id.btnDepositFamily){
            reason = getReason.getText().toString();
            String amountHelper = getAmount.getText().toString();
            if(amountHelper.isEmpty()){
                Toast.makeText(this, "Fill Amount", Toast.LENGTH_SHORT).show();
                return;
            }
            if(reason.isEmpty()){
                Toast.makeText(this, "Fill Reason", Toast.LENGTH_SHORT).show();
                return;
            }
            amount = Float.parseFloat(amountHelper);
            String date = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(new Date());
            protector.newFamilyTransaction(amount, date ,reason, "Family Account", "Deposit");
        }else if (id == R.id.btnTrasnferToAccount){
            reason = getReason.getText().toString();
            String amountHelper = getAmount.getText().toString();
            if(amountHelper.isEmpty()){
                Toast.makeText(this, "Fill Amount", Toast.LENGTH_SHORT).show();
                return;
            }
            if(reason.isEmpty()){
                Toast.makeText(this, "Fill Reason", Toast.LENGTH_SHORT).show();
                return;
            }
            amount = Float.parseFloat(amountHelper);
            if(protector.currentFamily.getFamilySavingsAccount().getBalance()<amount){
                Toast.makeText(this, "Inavlid Amount", Toast.LENGTH_SHORT).show();
                return;
            }
            String date = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(new Date());
            protector.familyTransfer(amount,"Family Savings","Family Account",date);
        }else if(id == R.id.btnTrasnferToSavings){
            reason = getReason.getText().toString();
            String amountHelper = getAmount.getText().toString();
            if(amountHelper.isEmpty()){
                Toast.makeText(this, "Fill Amount", Toast.LENGTH_SHORT).show();
                return;
            }
            if(reason.isEmpty()){
                Toast.makeText(this, "Fill Reason", Toast.LENGTH_SHORT).show();
                return;
            }
            amount = Float.parseFloat(amountHelper);
            if(protector.currentFamily.FamilyAccount.getBalance()<amount){
                Toast.makeText(this, "Inavlid Amount", Toast.LENGTH_SHORT).show();
                return;
            }
            String date = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(new Date());
            protector.familyTransfer(amount,"Family Account","Family Savings",date);
        }

        updateUi();
    }

    public Intent handleNavFamily(){

        if(currentUser.getFamily() != null){
            return new Intent(this, TheFamilyAcc.class);
        }else{
            return new Intent(this, NotInFamily.class);
        }
    }
}