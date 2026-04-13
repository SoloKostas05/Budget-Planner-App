package com.example.familybudgetapp.Database;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

import com.example.familybudgetapp.Member;
/**
 * Η κλάση User αναπαριστά τον πίνακα "users" στη βάση δεδομένων Room.
 * Αποθηκεύει τα στοιχεία ταυτοποίησης του χρήστη και συνδέεται με την κλάση Member
 * μέσω ξένου κλειδιού (Foreign Key) στο πεδίο memberId.
 * Ορίζει περιορισμό CASCADE κατά τη διαγραφή, ώστε αν διαγραφεί ένα μέλος,
 * να διαγράφεται αυτόματα και ο αντίστοιχος χρήστης.
 */
@Entity(
        tableName = "users",
        foreignKeys = @ForeignKey(
                entity = Member.class,
                parentColumns = "memberId",
                childColumns = "memberId",
                onDelete = ForeignKey.CASCADE
        ),
        indices = {@Index("memberId")}
)
public class User {
    /** Το μοναδικό αναγνωριστικό του χρήστη στη βάση (Primary Key). */
    @PrimaryKey(autoGenerate = true)
    public int id;
    /** Το όνομα χρήστη για την είσοδο στην εφαρμογή. */
    public String username;
    /** Το κρυπτογραφημένο hash του κωδικού πρόσβασης (SHA-256). */
    public String passwordHash;
    /** Σύνδεσμος με το ID της οντότητας Member. */
    public int memberId;

}

