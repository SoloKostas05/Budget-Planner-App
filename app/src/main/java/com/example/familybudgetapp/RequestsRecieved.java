package com.example.familybudgetapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.familybudgetapp.Database.AppDatabase;
import com.example.familybudgetapp.Database.SessionManager;

import java.util.List;
/**
 * Η κλάση RequestsRecieved διαχειρίζεται τη διεπαφή χρήστη για την προβολή
 * των εισερχόμενων προσκλήσεων από οικογένειες.
 * Χρησιμοποιεί έναν RecyclerView για την απεικόνιση της λίστας προσκλήσεων
 * και επιτρέπει την πλοήγηση ή την αποσύνδεση του χρήστη. [cite: 67]
 */
public class RequestsRecieved extends AppCompatActivity implements View.OnClickListener{

    private final Member currentUser = DataRepository.getUser();

    /**
     * Αρχικοποιεί τα γραφικά στοιχεία της οθόνης και συνδέει τη λίστα
     * εκκρεμών προσκλήσεων του τρέχοντος χρήστη με τον κατάλληλο Adapter.
     * @param savedInstanceState Η κατάσταση της εφαρμογής.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_requests_recieved);
        View navMe = findViewById(R.id.navMe);
        View navAdd = findViewById(R.id.navAdd);
        View navProtector = findViewById(R.id.navProtector);
        View navFamily = findViewById(R.id.navFamily);
        View navRequests = findViewById(R.id.navNotifications);
        RecyclerView recyclerView1 = findViewById(R.id.recyclerView);
        ImageView logout = findViewById(R.id.btnLogout);
        if (navMe != null) navMe.setOnClickListener(this);
        if (navAdd != null) navAdd.setOnClickListener(this);
        if (navProtector != null) navProtector.setOnClickListener(this);
        if (navFamily != null) navFamily.setOnClickListener(this);
        if (navRequests != null) navRequests.setOnClickListener(this);
        if (logout != null) logout.setOnClickListener(this);
        if(currentUser != null){
            List<Invite> requestList = currentUser.pendingInvites;
            recyclerView1.setLayoutManager(new LinearLayoutManager(this));
            FamilyItem adapter = new FamilyItem(requestList);
            recyclerView1.setAdapter(adapter);
        }
    }
    /**
     * Διαχειρίζεται τα γεγονότα κλικ για το μενού πλοήγησης και τη λειτουργία logout.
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
        }else if (id==R.id.btnLogout){
            SessionManager.logout(this);
            Intent intent = new Intent(this, login.class);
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