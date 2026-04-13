package com.example.familybudgetapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.familybudgetapp.Database.AppDatabase;
import com.example.familybudgetapp.Database.HashUtil;
import com.example.familybudgetapp.Database.SessionManager;
import com.example.familybudgetapp.Database.User;

import java.util.ArrayList;
import java.util.List;
/**
 * Η κλάση login διαχειρίζεται τη διεπαφή χρήστη για την είσοδο και την εγγραφή μελών.
 * Συντονίζει την αυθεντικοποίηση μέσω της βάσης δεδομένων και την πλήρη φόρτωση
 * του προφίλ του μέλους και της οικογένειάς του.
 */
public class login extends AppCompatActivity {

    EditText getUsername,getPassword;
    Button btnLogin,btnRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);

        getUsername = findViewById(R.id.getUsername);
        getPassword = findViewById(R.id.getPassword);
        btnLogin = findViewById(R.id.btnLogin);
        btnRegister = findViewById(R.id.btnRegister);

        AppDatabase db = AppDatabase.getInstance(this);
        btnLogin.setOnClickListener(v -> {
            String username = getUsername.getText().toString();
            String password = getPassword.getText().toString();

            // 1. Background Thread is required for this many DB hits
            new Thread(() -> {
                User user = db.userDao().getUser(username);

                if (user != null && user.passwordHash.equals(HashUtil.hashPassword(password))) {
                    // Load the main Member
                    Member member = db.memberDao().getMemberById(user.memberId);

                    // Load Member's private accounts
                    member.personalAccount = db.accountDao().getAccountById(member.personalId);
                    member.savingsAccount = db.accountDao().getAccountById(member.savingsId);
                    member.personalHistory = db.transactionDao().getPersonalTransactionsByMemberId(member.memberId);
                    member.savingsHistory = db.transactionDao().getSavingsTransactionsByMemberId(member.memberId);
                    List<Invite> invites = db.invitesDao().getInvitesByMemberId(member.memberId);
                    if (invites != null) {
                        for (Invite i : invites) {
                            i.setSender(db.familyDao().getFamilyById(i.getFamilyId()));
                            i.setReceiver(db.memberDao().getMemberById(i.getMemberId()));
                        }
                    }
                    member.pendingInvites = invites;
                    // Load Family if it exists
                    if (member.familyId != 0) {
                        Family f = db.familyDao().getFamilyById(member.familyId);
                        if (f != null) {
                            // LINK ACCOUNTS TO FAMILY
                            f.FamilyAccount = db.familyAccountDao().getFamilyAccountById(f.familyAccountId);
                            f.setFamilySavingsAccount(db.familyAccountDao().getFamilyAccountById(f.familySavingsId));
                            f.setFamilyHistory(db.transactionDao().getFamilyTransactionsByMemberId(member.memberId));
                            f.setFamilySavingsAccount(db.familyAccountDao().getFamilyAccountById(f.familySavingsId));
                            // IMPORTANT: Back-link the family to the member BEFORE calling other methods
                            member.currentFamily = f;
                            f.protector = db.memberDao().getMemberById(f.protectorId);
                            // Hydrate other family members
                            f.members = db.memberDao().getFamilyMembersById(f.familyId);
                            for (Member m : f.members) {
                                m.currentFamily = f; // Give every member the family reference
                                m.personalAccount = db.accountDao().getAccountById(m.personalId);

                            }
                        }
                    }

                    // 2. Update Repository and UI on Main Thread
                    runOnUiThread(() -> {
                        DataRepository.setUser(member);
                        SessionManager.saveUser(this, user.id);
                        startActivity(new Intent(this, personal.class));
                        finish();
                    });
                } else {
                    runOnUiThread(() -> Toast.makeText(this, "Invalid login", Toast.LENGTH_SHORT).show());
                }
            }).start();
        });


        btnRegister.setOnClickListener(v -> {

            String username = getUsername.getText().toString().trim();
            String password = getPassword.getText().toString().trim();

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            // Check if username already exists
            if (db.userDao().getUser(username) != null) {
                Toast.makeText(this, "Username already exists", Toast.LENGTH_SHORT).show();
                return;
            }

            Account personalAccount = new Account("Personal Account");
            Account savingsAccount = new Account("Personal Savings");

            int personalAccountId = (int) db.accountDao().insert(personalAccount);
            int savingsAccountId = (int) db.accountDao().insert(savingsAccount);

            Member member = new Member();
            member.name = username;
            member.email = username+"@mail.com";
            member.savingsId = savingsAccountId;
            member.personalId = personalAccountId;
            member.personalHistory = new ArrayList<>();
            member.savingsHistory = new ArrayList<>();
            member.pendingInvites = new ArrayList<>();
            member.isProtector = false;
            member.currentFamily = null;


            int memberId = (int) db.memberDao().insert(member);

            User user = new User();
            user.username = username;
            user.passwordHash = HashUtil.hashPassword(password);
            user.memberId = memberId;
            member.memberId = memberId;

            db.userDao().insert(user);

            Toast.makeText(this, "Registered successfully", Toast.LENGTH_SHORT).show();

        });
    }
}
