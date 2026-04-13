package com.example.familybudgetapp.Database;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.familybudgetapp.Member;

import java.util.List;
/**
 * Το interface MemberDao ορίζει τις λειτουργίες πρόσβασης στα δεδομένα
 * για τον πίνακα "Member" στη βάση δεδομένων Room.
 * Παρέχει μεθόδους για την εισαγωγή, αναζήτηση και ενημέρωση των στοιχείων
 * των μελών μιας οικογένειας.
 */
@Dao
public interface MemberDao {
    /**
     * Εισάγει ένα νέο μέλος στη βάση δεδομένων.
     * @param member Το αντικείμενο Member προς αποθήκευση.
     * @return Το αυτόματα παραγόμενο πρωτεύον κλειδί της εγγραφής.
     */
    @Insert
    long insert(Member member);

    // Changed table name to "Member" and column to "memberId"
    @Query("SELECT * FROM Member WHERE memberId = :id")
    Member getMemberById(int id);
    /**
     * Ανακτά μια λίστα με όλα τα μέλη που ανήκουν σε μια συγκεκριμένη οικογένεια.
     * @param id Το αναγνωριστικό της οικογένειας (familyId).
     * @return Μια λίστα (List) με τα μέλη που βρέθηκαν.
     */
    @Query("SELECT * FROM Member WHERE familyId = :id")
    List<Member> getFamilyMembersById(int id);

    @Update
    void update(Member user);

}
