package com.example.familybudgetapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.familybudgetapp.Database.AppDatabase;

import java.util.ArrayList;
import java.util.List;
/**
 * Η Activity CreateFamily διαχειρίζεται τη δημιουργία μιας νέας οικογένειας.
 * Επιτρέπει στον χρήστη να ορίσει όνομα οικογένειας και αρχικοποιεί
 * τον κοινό οικογενειακό λογαριασμό στη βάση δεδομένων.
 */
public class CreateFamily extends AppCompatActivity implements View.OnClickListener {

    private Member currentUser;
    private ImageView btnNavMe, btnNavFamily, btnNavAdd, btnNavProtector, navNotifications;
    private EditText etFamilyName;
    private Button btnCreate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_create_family);

        // 1. ΑΡΧΙΚΟΠΟΙΗΣΗ ΧΡΗΣΤΗ (ΣΗΜΑΝΤΙΚΟ!)
        currentUser = DataRepository.getUser();

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Σύνδεση Views
        btnNavMe = findViewById(R.id.navMe);
        btnNavFamily = findViewById(R.id.navFamily);
        btnNavAdd = findViewById(R.id.navAdd);
        btnNavProtector = findViewById(R.id.navProtector);
        navNotifications = findViewById(R.id.navNotifications);

        etFamilyName = findViewById(R.id.etFamilyName);

        // Βεβαιώσου ότι στο XML το ID είναι όντως btnCreate
        btnCreate = findViewById(R.id.btnCreate);

        // 2. LISTENERS (ΠΡΟΣΘΗΚΗ ΤΟΥ btnCreate)
        btnCreate.setOnClickListener(this);

        if(btnNavMe != null) btnNavMe.setOnClickListener(this);
        if(btnNavFamily != null) btnNavFamily.setOnClickListener(this);
        if(btnNavAdd != null) btnNavAdd.setOnClickListener(this);
        if(btnNavProtector != null) btnNavProtector.setOnClickListener(this);
        if(navNotifications != null) navNotifications.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        Intent intent = null;
        int id = v.getId();


        if (id == R.id.btnCreate) {
            intent = handleCreateFamily();
        }
        else if (id == R.id.navMe) {
            intent = new Intent(this, personal.class);
        }
        else if (id == R.id.navFamily) {
            intent = new Intent(this, NotInFamily.class);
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

    public Intent handleCreateFamily() {
        String familyName = etFamilyName.getText().toString().trim();

        if (familyName.isEmpty()) {
            etFamilyName.setError("Family name is required!");
            return null;
        }
        if (currentUser == null) {
            Toast.makeText(this, "Error: No user logged in", Toast.LENGTH_SHORT).show();
            return null;
        }


        FamilyAccount familyAccount = new FamilyAccount("Family Account");
        FamilyAccount familySavingsAccount = new FamilyAccount("Family Savings");


        Family newFamily = currentUser.createFamily(familyName);
        AppDatabase db = AppDatabase.getInstance(this);
        int familyAccountID = (int) db.familyAccountDao().insert(familyAccount);
        int familySavingsAccountID = (int) db.familyAccountDao().insert(familySavingsAccount);
        newFamily.familyAccountId = familyAccountID;
        newFamily.familySavingsId = familySavingsAccountID;
        newFamily.protectorId = currentUser.getMemberId();
        newFamily.setProtector(currentUser);
        newFamily.setFamilyHistory(new ArrayList<>());
        newFamily.commitPercentage = new ArrayList<>();
        newFamily.commitPercentage.add(10);
        int familyID = (int) db.familyDao().insert(newFamily);
        currentUser.familyId = familyID;

        Toast.makeText(CreateFamily.this, "Family '" + familyName + "' created!", Toast.LENGTH_SHORT).show();

        return new Intent(this, TheFamilyAcc.class);
    }
}