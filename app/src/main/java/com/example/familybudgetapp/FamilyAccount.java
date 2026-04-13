package com.example.familybudgetapp;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
/**
 * Η κλάση FamilyAccount αναπαριστά έναν κοινό λογαριασμό μιας οικογένειας.
 * Χρησιμοποιείται για την αποθήκευση και διαχείριση των εσόδων και εξόδων
 * που αφορούν όλα τα μέλη της οικογένειας.
 */
@Entity
public class FamilyAccount{

    @PrimaryKey(autoGenerate = true)
    private int familyAccountId ;
    private float balance ;
    private String type ;

    public FamilyAccount(String type){
        this.type = type ;
        this.balance = 0 ;
    }
    /**
     * Πραγματοποιεί κατάθεση ποσού στον λογαριασμό.
     * @param amount Το ποσό προς κατάθεση.
     */
    public void deposit(float amount){
        this.balance += amount ;
        System.out.println("Deposited: " + amount + ". New Balance: " + this.balance ) ;
    }
    /**
     * Πραγματοποιεί ανάληψη ποσού από τον λογαριασμό.
     * @param amount Το ποσό προς ανάληψη.
     */
    public void withdraw(float amount){

        if ( this.balance < amount ){
            System.out.println("Insuficient funds please type an amount up to " + amount + " $");
        }

        this.balance -= amount ;
        System.out.println("Withdrawn: " + amount + ". New Balance: " + this.balance ) ;

    }

    public float getBalance(){
        return this.balance ;
    }
    public String getType() {
        return this.type;
    }
    public int getFamilyAccountId() {
        return this.familyAccountId;
    }
    public void setFamilyAccountId(int familyAccountId) {
        this.familyAccountId = familyAccountId;
    }
    public void setBalance(float balance) {
        this.balance = balance;
    }
    public void setType(String type) {
        this.type = type;
    }



}