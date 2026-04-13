package com.example.familybudgetapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
/**
 * Η κλάση ProtectorMenu διαχειρίζεται το μενού επιλογών που είναι διαθέσιμο
 * αποκλειστικά στους "Προστάτες" (Protectors) μιας οικογένειας.
 * Περιλαμβάνει ελέγχους ασφαλείας κατά τη δημιουργία (onCreate) για την
 * επαλήθευση του ρόλου του χρήστη πριν την προβολή του περιεχομένου.
 */
public class ProtectorMenu extends AppCompatActivity implements View.OnClickListener{

    private Member currentUser ;
    /**
     * Ελέγχει την κατάσταση της συνεδρίας του χρήστη και τα δικαιώματα πρόσβασης.
     * Εάν ο χρήστης δεν είναι προστάτης, ανακατευθύνεται στην προσωπική του οθόνη.
     * @param savedInstanceState Η κατάσταση της εφαρμογής.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


        currentUser = DataRepository.getUser() ;
        if (currentUser == null) {
            Toast.makeText(this, "Session expired. Please login again.", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(this, login.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
            return;
        }
        if (!currentUser.isProtector){
            Toast.makeText(this, "You are not a protector", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(this, personal.class);
            startActivity(intent);
            return;
        }

        setContentView(R.layout.activity_protector_menu);

        View navMe = findViewById(R.id.navMe);
        View navAdd = findViewById(R.id.navAdd);
        View navProtector = findViewById(R.id.navProtector);
        View navFamily = findViewById(R.id.navFamily);
        View navRequests = findViewById(R.id.navNotifications);
        View btnFamilyTransaction = findViewById(R.id.btnFamilyTransactions);
        View btnMemberCommitment = findViewById(R.id.btnMemberCommitment);
        View btnSendRequest = findViewById(R.id.btnSendRequest);

        if (navMe != null) navMe.setOnClickListener(this);
        if (navAdd != null) navAdd.setOnClickListener(this);
        if (navProtector != null) navProtector.setOnClickListener(this);
        if (navFamily != null) navFamily.setOnClickListener(this);
        if (navRequests != null) navRequests.setOnClickListener(this);
        if (btnFamilyTransaction != null)  btnFamilyTransaction.setOnClickListener(this);
        if (btnMemberCommitment != null) btnMemberCommitment.setOnClickListener(this);
        if (btnSendRequest != null) btnSendRequest.setOnClickListener(this);
    }

    public void onClick(View v){
        int id = v.getId();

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
        }else if(id == R.id.btnFamilyTransactions){
            Intent intent = new Intent(this, FamilyTransaction.class);
            startActivity(intent);
        }else if(id == R.id.btnMemberCommitment){
            Intent intent = new Intent(this, MemberCommitment.class);
            startActivity(intent);
        }else if(id == R.id.btnSendRequest){
            Intent intent = new Intent(this, SendRequest.class);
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