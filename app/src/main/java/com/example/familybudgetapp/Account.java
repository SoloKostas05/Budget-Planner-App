package com.example.familybudgetapp;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
/**
 * Η κλάση Account αναπαριστά έναν οικονομικό λογαριασμό ενός μέλους.
 * Χρησιμοποιείται ως Room Entity για την αποθήκευση στη βάση δεδομένων.
 * Περιλαμβάνει το τρέχον υπόλοιπο και το όνομα του λογαριασμού.
 */
@Entity
public class Account {

    @PrimaryKey(autoGenerate = true)
    private int accountId;
    private float balance;
    private String type;

    public Account(String type) {
        this.type = type;
        this.balance = 0;
    }
    /**
     * Ενημερώνει το υπόλοιπο του λογαριασμού μετά από μια συναλλαγή.
     * @param amount Το ποσό της συναλλαγής (θετικό για κατάθεση, αρνητικό για ανάληψη).
     */
    public void deposit(float amount) {
        this.balance += amount;
    }

    public void set(float x){
        this.balance = x ;
    }
    public void withdraw(float amount) {
        if (balance >= amount) {
            this.balance -= amount;
        }
    }
    /**
     * Επιστρέφει το τρέχον διαθέσιμο υπόλοιπο.
     * @return Το υπόλοιπο σε ευρώ.
     */
    public float getBalance() {
        return balance;
    }

    public String getAccountName() {
        return this.type;
    }

    public int getAccountId() {
        return this.accountId;
    }

    public String getType() {
        return this.type;
    }

    public void setAccountId(int accountId) {
        this.accountId = accountId;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setBalance(float balance) {
        this.balance = balance;
    }
}




