package com.example.familybudgetapp.Database;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.familybudgetapp.Account;
/**
 * Το interface AccountDao ορίζει τις λειτουργίες πρόσβασης στα δεδομένα
 * για τον πίνακα των λογαριασμών (Account).
 * Χρησιμοποιείται από τη Room Library για την αυτόματη παραγωγή του κώδικα
 * εκτέλεσης των SQL ερωτημάτων.
 */
@Dao
public interface AccountDao {
    /**
     * Εισάγει έναν νέο λογαριασμό στη βάση δεδομένων.
     * @param account Το αντικείμενο Account προς εισαγωγή.
     * @return Το αυτόματα παραγόμενο ID της νέας εγγραφής.
     */
    @Insert
    long insert(Account account);
    /**
     * Αναζητά έναν λογαριασμό βάσει του μοναδικού αναγνωριστικού του.
     * @param id Το ID του λογαριασμού.
     * @return Το αντικείμενο Account που βρέθηκε ή null.
     */
    @Query("SELECT * FROM Account WHERE accountId = :id")
    Account getAccountById(int id);

    @Update
    void update(Account personalAccount);
}
