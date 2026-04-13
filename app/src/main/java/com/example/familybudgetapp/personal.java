package com.example.familybudgetapp;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast ;

/**
 * Η κλάση personal αποτελεί την κύρια οθόνη του μέλους (Dashboard).
 * Εμφανίζει τα τρέχοντα υπόλοιπα του προσωπικού και αποταμιευτικού λογαριασμού
 * και παρέχει πρόσβαση σε στατιστικά στοιχεία και στο κεντρικό μενού πλοήγησης.
 */
public class personal extends AppCompatActivity implements View.OnClickListener {

    // 1. Δήλωση Μεταβλητών
    private Member currentUser;
    private TextView  tvBalance, tvSavings;
    private ImageView btnNavMe,btnNavFamily ,btnNavAdd, btnNavProtector,navNotifications; // menu buttons
    private Button btnSeeMorePersonal ,  btnSeeMorePersonalSavings; // other buttons


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_personal);

        // Λήψη δεδομένων χρήστη
        currentUser = DataRepository.getUser();

        // 2. Σύνδεση με το XML (ΔΙΟΡΘΩΣΗ 1 & 2: Πρώτα τα βρίσκουμε!)
        // Προσοχή: Βεβαιώσου ότι στο XML υπάρχουν αυτά τα IDs
        tvBalance = findViewById(R.id.tvBalance);
        tvSavings = findViewById(R.id.tvSavings); // Αν δεν υπάρχει στο XML, σβήσε αυτή τη γραμμή
        // tvWelcome = findViewById(R.id.tvWelcome); // Το έχεις σε σχόλιο, οκ.

        // connect buttons to xml

        // menu
        btnNavMe = findViewById(R.id.navMe);
        btnNavFamily = findViewById(R.id.navFamily);
        btnNavAdd = findViewById(R.id.navAdd);
        btnNavProtector = findViewById(R.id.navProtector);
        navNotifications = findViewById(R.id.navNotifications);


        btnSeeMorePersonal = findViewById(R.id.btnSeeMorePersonal);
        btnSeeMorePersonalSavings = findViewById(R.id.btnSeeMorePersonalSavings);

        // 3. Listeners


        btnNavMe.setOnClickListener(this);
        btnNavFamily.setOnClickListener(this);
        btnNavAdd.setOnClickListener(this);
        btnNavProtector.setOnClickListener(this);
        navNotifications.setOnClickListener(this);


        btnSeeMorePersonal.setOnClickListener(this);
        btnSeeMorePersonalSavings.setOnClickListener(this);

        // 4. Ενημέρωση Οθόνης (Αφού τα έχουμε βρει όλα)
        updateUI();

    } // Τέλος onCreate


    @Override
    protected void onResume(){
        super.onResume();
        updateUI(); // Ανανέωση όταν επιστρέφεις
    }
    /**
     * Ενημερώνει τα στοιχεία της διεπαφής χρήστη (UI) με τα τρέχοντα δεδομένα
     * υπολοίπου του συνδεδεμένου μέλους (Member).
     */
    private void updateUI(){
        // Ελέγχουμε αν βρέθηκαν τα TextViews για να μην κρασάρει
        if(tvBalance != null && currentUser != null){
            tvBalance.setText(currentUser.getPersonalAccount().getBalance() + " €");
        }

        if(tvSavings != null && currentUser != null){
            tvSavings.setText(currentUser.getSavingsAccount().getBalance() + " €");
        }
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
            intent = new Intent(this,ProtectorMenu.class);
        }else if( id == R.id.navNotifications){
            intent = new Intent(this,RequestsRecieved.class);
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
    /**
     * Διαχειρίζεται την πλοήγηση προς την οθόνη της οικογένειας.
     * Επιστρέφει διαφορετικό Intent ανάλογα με το αν ο χρήστης ανήκει ήδη σε οικογένεια.
     * @return Intent για την οθόνη TheFamilyAcc ή NotInFamily.
     */
    public Intent handleNavFamily(){

        if(currentUser.getFamily() != null){
            return new Intent(this, TheFamilyAcc.class);
        }else{
            return new Intent(this, NotInFamily.class);
        }
    }

}