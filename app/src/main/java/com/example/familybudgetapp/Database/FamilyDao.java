package com.example.familybudgetapp.Database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.familybudgetapp.Family;
/**
 * Το interface FamilyDao παρέχει τις μεθόδους πρόσβασης στα δεδομένα
 * για την οντότητα Family στον πίνακα "families".
 * Περιλαμβάνει λειτουργίες εισαγωγής, αναζήτησης, ενημέρωσης και διαγραφής εγγραφών.
 */
@Dao
public interface FamilyDao {
    /**
     * Εισάγει μια νέα οικογένεια στη βάση δεδομένων.
     * @param family Το αντικείμενο Family προς αποθήκευση.
     * @return Το αυτόματα παραγόμενο ID της εγγραφής.
     */
    @Insert
    long insert(Family family);
    /**
     * Αναζητά μια οικογένεια βάσει του ID της.
     * @param familyId Το αναγνωριστικό της οικογένειας.
     * @return Το αντικείμενο Family που βρέθηκε.
     */
    @Query("SELECT * FROM families WHERE familyId = :familyId")
    Family getFamilyById(int familyId);
    /**
     * Ενημερώνει τα στοιχεία μιας υπάρχουσας οικογένειας στη βάση.
     * @param family Το αντικείμενο με τα νέα δεδομένα.
     */
    @Update
    void update(Family family);
    /**
     * Διαγράφει μια οικογένεια από τη βάση δεδομένων.
     * @param family Το αντικείμενο προς διαγραφή.
     */
    @Delete
    void delete(Family family);
}
