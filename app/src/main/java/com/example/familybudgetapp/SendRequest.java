package com.example.familybudgetapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
/**
 * Η κλάση SendRequest διαχειρίζεται τη διεπαφή χρήστη που επιτρέπει στον προστάτη
 * της οικογένειας να στέλνει προσκλήσεις σε άλλα μέλη χρησιμοποιώντας το όνομα χρήστη τους.
 * Υλοποιεί την απαίτηση του συστήματος για επέκταση των μελών της οικογένειας.
 */
public class SendRequest extends AppCompatActivity implements View.OnClickListener{

    EditText Send;
    private Member currentUser;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_send_request);

        currentUser = DataRepository.getUser();

        View navMe = findViewById(R.id.navMe);
        View navAdd = findViewById(R.id.navAdd);
        View navProtector = findViewById(R.id.navProtector);
        View navFamily = findViewById(R.id.navFamily);
        View navRequests = findViewById(R.id.navNotifications);
        View btnSend = findViewById(R.id.btnSend);
        Send = findViewById(R.id.getMemberId);

        if (navMe != null) navMe.setOnClickListener(this);
        if (navAdd != null) navAdd.setOnClickListener(this);
        if (navProtector != null) navProtector.setOnClickListener(this);
        if (navFamily != null) navFamily.setOnClickListener(this);
        if (navRequests != null) navRequests.setOnClickListener(this);
        if (btnSend != null) btnSend.setOnClickListener(this);
        if (Send != null) Send.setOnClickListener(this);

    }
    /**
     * Διαχειρίζεται τα γεγονότα κλικ για την πλοήγηση και την αποστολή πρόσκλησης.
     * Ελέγχει αν το πεδίο εισαγωγής είναι κενό πριν καλέσει τη μέθοδο sendInvite.
     * @param v Το View που δέχτηκε το κλικ.
     */
    public void onClick(View v) {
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
        } else if (id == R.id.btnSend) {
            if (!Send.getText().toString().isEmpty() && currentUser != null){
                String username = Send.getText().toString();
                //make the sendInvite method in Protector class to find the user by the id and send the invite and make it static
                currentUser.sendInvite(SendRequest.this,username);
            }else{
                Toast.makeText(this,"Give Member's ID",Toast.LENGTH_SHORT);
            }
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