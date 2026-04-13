package com.example.familybudgetapp;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;
/**
 * Η κλάση Invite αναπαριστά μια πρόσκληση που αποστέλλεται από μια οικογένεια
 * προς έναν χρήστη για να συμμετάσχει σε αυτήν.
 * Είναι οντότητα της βάσης δεδομένων (Room Entity) στον πίνακα "invites".
 */
@Entity(tableName = "invites")
public class Invite{
    @PrimaryKey(autoGenerate = true)
    private int inviteId ;
    private int memberId ;
    private int familyId ;
    @Ignore
    private Family sender ;
    @Ignore
    private Member receiver ;
    public Invite() {

    }
    /**
     * Δημιουργεί μια νέα πρόσκληση συνδέοντας μια οικογένεια με έναν χρήστη.
     * @param sender Η οικογένεια που στέλνει την πρόσκληση.
     * @param receiver Το μέλος που λαμβάνει την πρόσκληση.
     */
    public Invite(Family sender,Member receiver){
        this.memberId = receiver.getMemberId() ;
        this.sender = sender ;
        this.receiver = receiver ;
    }

    public Family getFamily(){
        return this.sender ;
    }

    public Member getReceiver() {
        return receiver;
    }
    /**
     * Επιστρέφει την οικογένεια που έστειλε την πρόσκληση.
     * @return Το αντικείμενο Family του αποστολέα.
     */
    public Family getSender(){
        return this.sender ;
    }
    public int getMemberId() {
        return memberId;
    }
    public int getInviteId() {
        return inviteId;
    }
    public void setInviteId(int inviteId) {
        this.inviteId = inviteId;
    }
    public void setMemberId(int memberId) {
        this.memberId = memberId;
    }
    public void setSender(Family sender) {
        this.sender = sender;
    }
    public void setReceiver(Member receiver) {
        this.receiver = receiver;
    }

    public int getFamilyId(){
        return familyId ;
    }
    public void setFamilyId(int familyId){
        this.familyId = familyId ;
    };

}