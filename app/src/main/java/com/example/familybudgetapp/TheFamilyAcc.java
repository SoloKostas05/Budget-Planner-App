package com.example.familybudgetapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.room.Update;
/**
 * Η κλάση TheFamilyAcc διαχειρίζεται τη διεπαφή χρήστη για τον οικογενειακό λογαριασμό.
 * Εμφανίζει τα τρέχοντα υπόλοιπα της οικογένειας και παρέχει επιλογές για
 * αποχώρηση από την οικογένεια, καθώς και πλοήγηση στις αναλυτικές στατιστικές.
 */
public class TheFamilyAcc extends AppCompatActivity implements View.OnClickListener {

    private Member currentUser;
    private ImageView btnNavMe, btnNavFamily, btnNavAdd, btnNavProtector, navNotifications; // menu buttons
    private Button btnLeaveFamily;
    private TextView tvBalance, tvSavings;

    // Προσθήκη των μεταβλητών για τα κουμπιά "See More"
    private View btnSeeMoreBalance, btnSeeMoreSavings;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_the_family_acc); //

        currentUser = DataRepository.getUser();

        // Αρχικοποίηση Menu Buttons
        btnNavMe = findViewById(R.id.navMe);
        btnNavFamily = findViewById(R.id.navFamily);
        btnNavAdd = findViewById(R.id.navAdd);
        btnNavProtector = findViewById(R.id.navProtector);
        navNotifications = findViewById(R.id.navNotifications);

        btnLeaveFamily = findViewById(R.id.btnLeave);

        // Αρχικοποίηση See More Buttons (σύνδεση με τα IDs του XML)
        btnSeeMoreBalance = findViewById(R.id.btnSeeMorePersonal); //
        btnSeeMoreSavings = findViewById(R.id.btnSeeMorePersonalSavings); //

        tvBalance = findViewById(R.id.tvBalance);
        tvSavings = findViewById(R.id.tvSavings);


        // Listeners
        btnNavMe.setOnClickListener(this);
        btnNavFamily.setOnClickListener(this);
        btnNavAdd.setOnClickListener(this);
        btnNavProtector.setOnClickListener(this);
        navNotifications.setOnClickListener(this);
        btnLeaveFamily.setOnClickListener(this);

        // Listeners για τα νέα κουμπιά
        btnSeeMoreBalance.setOnClickListener(this); //
        btnSeeMoreSavings.setOnClickListener(this); //

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        UpdateUI();
    }
    /**
     * Ενημερώνει τα TextViews της οθόνης με τα τρέχοντα υπόλοιπα του
     * οικογενειακού τρεχούμενου και αποταμιευτικού λογαριασμού.
     */
    private void UpdateUI(){
        if(tvBalance != null && currentUser!=null && currentUser.currentFamily != null && currentUser.currentFamily.FamilyAccount != null){
            tvBalance.setText(currentUser.currentFamily.FamilyAccount.getBalance() + " €");
        }
        if(tvSavings != null && currentUser!=null &&currentUser.currentFamily != null && currentUser.currentFamily.getFamilySavingsAccount() != null) {
            tvSavings.setText(currentUser.currentFamily.getFamilySavingsAccount().getBalance() + " €");
        }
    }
    /**
     * Διαχειρίζεται τα γεγονότα κλικ για το κεντρικό μενού, την αποχώρηση από
     * την οικογένεια και την προβολή στατιστικών στοιχείων.
     * @param v Το View που δέχτηκε το κλικ.
     */
    @Override
    public void onClick(View v) {
        Intent intent = null;
        int id = v.getId();

        // Menu buttons logic
        if (id == R.id.navMe) {
            intent = new Intent(this, personal.class);
        } else if (id == R.id.navFamily) {
            intent = handleNavFamily() ;
        } else if (id == R.id.navAdd) {
            intent = new Intent(this, declareTransaction.class);
        }else if(id == R.id.navProtector) {
            intent = new Intent(this, ProtectorMenu.class);
        }else if(id == R.id.navNotifications){
            intent = new Intent(this, RequestsRecieved.class);
        }else if (id == R.id.btnLeave) {
            currentUser.leaveFamily(this);
            intent = new Intent(this, NotInFamily.class);
        }else if (id == R.id.btnSeeMorePersonal) {
            intent = new Intent(this, seeFamilyStatistics.class); //
        } else if (id == R.id.btnSeeMorePersonalSavings) {
            intent = new Intent(this, seeFamilySavingsStatistics.class); //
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