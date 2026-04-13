package com.example.familybudgetapp.Database;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.familybudgetapp.FamilyAccount;
/**
 * Το interface FamilyAccountDao παρέχει τις μεθόδους για την εκτέλεση
 * λειτουργιών CRUD (Create, Read, Update) στον πίνακα FamilyAccount.
 * Αποτελεί τμήμα του επιπέδου πρόσβασης δεδομένων (DAL) της εφαρμογής.
 */
@Dao
public interface FamilyAccountDao {
    /**
     * Εισάγει έναν νέο οικογενειακό λογαριασμό στη βάση δεδομένων.
     * @param familyAccount Το αντικείμενο FamilyAccount προς αποθήκευση.
     * @return Το αυτόματα παραγόμενο πρωτεύον κλειδί της εγγραφής.
     */
    @Insert
    long insert(FamilyAccount familyAccount);
    /**
     * Ανακτά έναν οικογενειακό λογαριασμό χρησιμοποιώντας το μοναδικό του ID.
     * @param id Το αναγνωριστικό του λογαριασμού.
     * @return Το αντικείμενο FamilyAccount που αντιστοιχεί στο ID.
     */
    @Query("SELECT * FROM FamilyAccount WHERE familyAccountId = :id")
    FamilyAccount getFamilyAccountById(int id);
    /**
     * Ενημερώνει τα στοιχεία ενός υπάρχοντος οικογενειακού λογαριασμού.
     * @param familyAccount Το αντικείμενο με τα νέα δεδομένα προς ενημέρωση.
     */
    @Update
    void update(FamilyAccount familyAccount);
}
