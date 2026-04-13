package com.example.familybudgetapp.Database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.familybudgetapp.Invite;

import java.util.List;
/**
 * Το interface InvitesDao παρέχει τις μεθόδους πρόσβασης στα δεδομένα
 * για τον πίνακα "invites".
 * Επιτρέπει την εισαγωγή νέων προσκλήσεων, την αναζήτηση προσκλήσεων
 * ανά μέλος και τη διαγραφή τους μετά την αποδοχή ή απόρριψη.
 */
@Dao
public interface InvitesDao {
    /**
     * Εισάγει μια νέα πρόσκληση στη βάση δεδομένων.
     * @param invite Το αντικείμενο Invite προς αποθήκευση.
     * @return Το αυτόματα παραγόμενο αναγνωριστικό (ID) της πρόσκλησης.
     */
    @Insert
    long insert(Invite invite);
    /**
     * Επιστρέφει μια λίστα με όλες τις εκκρεμείς προσκλήσεις για ένα συγκεκριμένο μέλος.
     * @param memberId Το ID του μέλους που έλαβε τις προσκλήσεις.
     * @return Λίστα αντικειμένων Invite.
     */
    @Query("SELECT * FROM invites WHERE memberId = :memberId")
    List<Invite> getInvitesByMemberId(int memberId);

    @Query("SELECT * FROM invites WHERE inviteId = :inviteId AND memberId = :memberId")
    Invite getInviteById(int inviteId, int memberId);
    /**
     * Διαγράφει μια πρόσκληση από τη βάση δεδομένων.
     * @param invite Το αντικείμενο Invite προς διαγραφή.
     */
    @Delete
    void delete(Invite invite);
}
