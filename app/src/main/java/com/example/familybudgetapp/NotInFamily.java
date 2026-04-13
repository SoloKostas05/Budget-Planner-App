package com.example.familybudgetapp;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.Toast;
/**
 * Η κλάση NotInFamily διαχειρίζεται τη διεπαφή χρήστη για μέλη που δεν ανήκουν σε οικογένεια.
 * Παρέχει επιλογές για τη δημιουργία νέας οικογένειας και πλοήγηση στις υπόλοιπες
 * λειτουργίες της εφαρμογής μέσω του κεντρικού μενού.
 */
public class NotInFamily extends AppCompatActivity implements View.OnClickListener {

    // 1. Δήλωση Μεταβλητών
    private Member currentUser;
    private Button btnCreateFamily;

    // Menu buttons (Τώρα έχουν τα ίδια ονόματα με το Personal activity)
    private ImageButton btnNavMe, btnNavFamily, btnNavAdd, btnNavProtector, navNotifications;
    /**
     * Αρχικοποιεί τα γραφικά στοιχεία της οθόνης και ορίζει τους απαραίτητους
     * listeners για την αλληλεπίδραση με τον χρήστη.
     * @param savedInstanceState Η κατάσταση της εφαρμογής.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_not_in_family);


        currentUser = DataRepository.getUser();

        // 2. Σύνδεση με το XML (Με τα ΝΕΑ σωστά IDs)
        btnCreateFamily = findViewById(R.id.btnCreateFamily);

        btnNavMe = findViewById(R.id.navMe);
        btnNavFamily = findViewById(R.id.navFamily);
        btnNavAdd = findViewById(R.id.navAdd);
        btnNavProtector = findViewById(R.id.navProtector);
        navNotifications = findViewById(R.id.navNotifications);

        // 3. Listeners
        if(btnCreateFamily != null) btnCreateFamily.setOnClickListener(this);

        if(btnNavMe != null) btnNavMe.setOnClickListener(this);
        if(btnNavFamily != null) btnNavFamily.setOnClickListener(this);
        if(btnNavAdd != null) btnNavAdd.setOnClickListener(this);
        if(btnNavProtector != null) btnNavProtector.setOnClickListener(this);
        if(navNotifications != null) navNotifications.setOnClickListener(this);
    }
    /**
     * Διαχειρίζεται τα γεγονότα κλικ για την πλοήγηση μεταξύ των οθονών.
     * Περιλαμβάνει ειδικό χειρισμό (Toast) για την περίπτωση που ο χρήστης
     * βρίσκεται ήδη στην οθόνη της οικογένειας χωρίς να ανήκει σε μία.
     * @param v Το View που δέχτηκε το κλικ.
     */
    @Override
    public void onClick(View v) {
        Intent intent = null;
        int id = v.getId();

        if (id == R.id.btnCreateFamily) {
            intent = new Intent(this, CreateFamily.class);
        }
        else if (id == R.id.navMe) {
            intent = new Intent(this, personal.class);
        }
        else if (id == R.id.navFamily) {
            // Είμαστε ήδη εδώ
            Toast.makeText(this, "You are currently not in a family", Toast.LENGTH_SHORT).show();
        }
        else if (id == R.id.navAdd) {
            intent = new Intent(this, declareTransaction.class);
        }
        else if (id == R.id.navProtector) {
            intent = new Intent(this, ProtectorMenu.class);
        }
        else if (id == R.id.navNotifications) {
            intent = new Intent(this, RequestsRecieved.class);
        }

        if (intent != null) {
            startActivity(intent);
        }
    }
}