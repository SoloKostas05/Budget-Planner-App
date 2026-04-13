package com.example.familybudgetapp;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent ;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * Η κλάση declareTransaction είναι υπεύθυνη για τη διαχείριση της οθόνης
 * όπου ο χρήστης δηλώνει νέες καταθέσεις, αναλήψεις και μεταφορές χρημάτων.
 * Παρέχει τη διασύνδεση μεταξύ του UI και της λογικής των συναλλαγών του μέλους. [cite: 67]
 */
public class declareTransaction extends AppCompatActivity implements View.OnClickListener {

    // 1. Δήλωση Μεταβλητών
    private Member currentUser;
    private TextView tvBalance, tvSavings ;
    private EditText etAmount , etReason;

    private ImageView btnNavMe,btnNavFamily ,btnNavAdd, btnNavProtector,navNotifications; // menu buttons

    private Button btnDeposit, btnWithdraw, btnTrasnferToPersonal, btnTrasnferToSavings;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_declare_transaction);

        // Λήψη δεδομένων χρήστη
        currentUser = DataRepository.getUser();

        // 2. Σύνδεση με το XML (ΔΙΟΡΘΩΣΗ 1 & 2: Πρώτα τα βρίσκουμε!)
        // Προσοχή: Βεβαιώσου ότι στο XML υπάρχουν αυτά τα IDs
        tvBalance = findViewById(R.id.tvBalance);
        tvSavings = findViewById(R.id.tvSavings); // Αν δεν υπάρχει στο XML, σβήσε αυτή τη γραμμή


        etAmount = findViewById(R.id.etAmount);
        etReason = findViewById(R.id.etReason);



        // 3. Σύνδεση με το XML

        // menu buttons

        btnNavMe = findViewById(R.id.navMe);
        btnNavFamily = findViewById(R.id.navFamily);
        btnNavAdd = findViewById(R.id.navAdd);
        btnNavProtector = findViewById(R.id.navProtector);
        navNotifications = findViewById(R.id.navNotifications);

        // more buttons

        btnDeposit = findViewById(R.id.btnDeposit);
        btnWithdraw = findViewById(R.id.btnWithdraw);
        btnTrasnferToPersonal = findViewById(R.id.btnTrasnferToPersonal);
        btnTrasnferToSavings = findViewById(R.id.btnTrasnferToSavings);


        // listeners menu

        btnNavMe.setOnClickListener(this);
        btnNavFamily.setOnClickListener(this);
        btnNavAdd.setOnClickListener(this);
        btnNavProtector.setOnClickListener(this);
        navNotifications.setOnClickListener(this);

        // other listeners

        btnDeposit.setOnClickListener(this);
        btnWithdraw.setOnClickListener(this);
        btnTrasnferToPersonal.setOnClickListener(this);
        btnTrasnferToSavings.setOnClickListener(this);

        updateUI();
    } // on create


    @Override
    protected void onResume(){
        super.onResume();
        updateUI();
    }

    private void updateUI(){
        if(tvBalance != null && currentUser != null){
            tvBalance.setText(currentUser.getPersonalAccount().getBalance() + "€");
        }
        if(tvSavings != null && currentUser != null){
            tvSavings.setText(currentUser.getSavingsAccount().getBalance() + "€");
        }


    }
    @Override
    public void onClick(View v){
        Intent intent = null ;
        int id = v.getId();

        // menu buttons

        if ( id == R.id.navMe){
            intent = new Intent(this,personal.class);
        }else if ( id == R.id.navFamily){
            intent = handleNavFamily();
        }else if ( id == R.id.navAdd){
            // you are already here
            Toast.makeText(this, "you are already here", Toast.LENGTH_SHORT).show();
        }else if ( id == R.id.navProtector){
            intent = new Intent(this, ProtectorMenu.class);
        }else if( id == R.id.navNotifications){
            intent = new Intent(this, RequestsRecieved.class);
        }


        //other buttons


        if ( id == R.id.btnDeposit){
            handleTransaction("Deposit");
        }else if ( id == R.id.btnWithdraw){
            handleTransaction("Withdraw");
        }else if( id == R.id.btnTrasnferToPersonal){
            handleTransfer("TransferToPersonal");
        }else if ( id == R.id.btnTrasnferToSavings){
            handleTransfer("TransferToSavings");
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
    /**
     * Εκτελεί τη διαδικασία της συναλλαγής (κατάθεση ή ανάληψη).
     * Ελέγχει την εγκυρότητα του ποσού και ενημερώνει το υπόλοιπο του λογαριασμού.
     * @param type Ο τύπος της συναλλαγής ("Deposit" ή "Withdraw").
     */
    private void handleTransaction(String type) {
        String amountText = etAmount.getText().toString();
        String reasonText = etReason.getText().toString();

        if (amountText.isEmpty()) {
            etAmount.setError("Please enter amount");
            return;
        }
        if( reasonText.isEmpty()){
            reasonText = "User Action";

        }

        float amount = Float.parseFloat(amountText);
        String date = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(new Date());

        // Κλήση της μεθόδου από το Member.java
        Transaction tempTransaction = new Transaction(amount, date, reasonText, "Personal Account", type, currentUser.getMemberId()) ;

        boolean check = tempTransaction.checkComparedToBalance(currentUser.getPersonalAccount().getBalance() ) ;
        if ( check == false ){
            Toast.makeText(this, "Invalid Amount", Toast.LENGTH_SHORT).show();
            return ;
        }
        currentUser.newTransaction(amount, date, reasonText, "Personal Account", type);

        // Ενημέρωση Οθόνης
        tvBalance.setText(currentUser.getPersonalAccount().getBalance() + " €");

        etAmount.setText(""); // Καθαρισμός πεδίου
        etReason.setText("");
        Toast.makeText(this, "Success!", Toast.LENGTH_SHORT).show();
    }

    private void handleTransfer(String type){
        String amountText = etAmount.getText().toString();
        String reasonText = etReason.getText().toString().trim();

        if (amountText.isEmpty()) {
            etAmount.setError("Please enter amount");
            return;
        }
        if( reasonText.isEmpty()){
            reasonText = "User Action" ;
        }

        float amount = Float.parseFloat(amountText);
        String date = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(new Date());

        String sender = "" ;
        String receiver = "";
        if( type.equals("TransferToPersonal")){
            sender = "Personal Savings";
        }else if(type.equals("TransferToSavings")){
            sender = "Personal Account";
        }

        Transaction tempTransaction = new Transaction(amount, date, reasonText, sender, type, currentUser.getMemberId()) ;


        float balanceToCheck = 0;

        if (type.equals("TransferToPersonal")) {
            // Από Savings -> Personal, άρα ελέγχω τα Savings
            balanceToCheck = currentUser.getSavingsAccount().getBalance();
        } else {
            // Από Personal -> Savings, άρα ελέγχω το Personal
            balanceToCheck = currentUser.getPersonalAccount().getBalance();
        }

        boolean check = tempTransaction.checkComparedToBalance(balanceToCheck);

        currentUser.newTransaction(amount,date, reasonText , sender , "Transfer");


        // Ενημέρωση Οθόνης
        tvBalance.setText(currentUser.getPersonalAccount().getBalance() + " €");
        tvSavings.setText(currentUser.getSavingsAccount().getBalance() + " €");



        etAmount.setText("");
        etReason.setText("");
        Toast.makeText(this, "Success!", Toast.LENGTH_SHORT).show();
    }
}