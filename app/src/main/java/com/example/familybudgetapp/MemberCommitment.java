package com.example.familybudgetapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;
/**
 * Η κλάση MemberCommitment επιτρέπει στον χρήστη (κυρίως στον προστάτη)
 * να βλέπει τα ποσοστά συμμετοχής (commitment percentages) όλων των μελών
 * της οικογένειας μέσω μιας λίστας RecyclerView.
 */
public class MemberCommitment extends AppCompatActivity implements View.OnClickListener {
    private Member currentUser;
    private List<Member> memberList;
    private List<Integer> memberCommitPersentage;
    /**
     * Αρχικοποιεί την οθόνη, συνδέει τα γραφικά στοιχεία και ρυθμίζει
     * τον Adapter για την εμφάνιση των μελών της οικογένειας.
     * @param savedInstanceState Η κατάσταση της εφαρμογής.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_member_commitment);

        currentUser = DataRepository.getUser();

        View navMe = findViewById(R.id.navMe);
        View navAdd = findViewById(R.id.navAdd);
        View navProtector = findViewById(R.id.navProtector);
        View navFamily = findViewById(R.id.navFamily);
        View navRequests = findViewById(R.id.navNotifications);
        RecyclerView recyclerView = findViewById(R.id.recyclerView);


        if (navMe != null) navMe.setOnClickListener(this);
        if (navAdd != null) navAdd.setOnClickListener(this);
        if (navProtector != null) navProtector.setOnClickListener(this);
        if (navFamily != null) navFamily.setOnClickListener(this);
        if (navRequests != null) navRequests.setOnClickListener(this);


        memberList = DataRepository.getUser().getFamily().getFamilyMembers();// for some reason when the member is protetor the current family is null
        memberCommitPersentage = DataRepository.getUser().getFamily().commitPercentage;

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        MemberItem adapter = new MemberItem(memberList,memberCommitPersentage);
        recyclerView.setAdapter(adapter);
    }
    /**
     * Διαχειρίζεται την πλοήγηση του χρήστη προς άλλες οθόνες της εφαρμογής
     * βάσει του στοιχείου του μενού που επιλέχθηκε.
     * @param v Το View που δέχτηκε το κλικ.
     */
    @Override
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