package com.example.familybudgetapp.Database;


import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.familybudgetapp.Transaction;

import java.util.List;
/**
 * Το interface TransactionDao παρέχει τις μεθόδους πρόσβασης στα δεδομένα
 * για τον πίνακα "transactions".
 * Περιλαμβάνει εξειδικευμένα ερωτήματα για το διαχωρισμό των συναλλαγών
 * σε προσωπικές, αποταμιευτικές και οικογενειακές ανά μέλος.
 */
@Dao
public interface TransactionDao {
    /**
     * Εισάγει μια νέα συναλλαγή στη βάση δεδομένων.
     * @param transaction Το αντικείμενο Transaction προς αποθήκευση.
     * @return Το αυτόματα παραγόμενο ID της συναλλαγής.
     */
    @Insert
    long insert(Transaction transaction);
    /**
     * Ανακτά το ιστορικό προσωπικών συναλλαγών ενός συγκεκριμένου μέλους.
     * @param memberId Το ID του μέλους.
     * @return Λίστα με αντικείμενα Transaction τύπου 'Personal Account'.
     */
    @Query("SELECT * FROM transactions WHERE memberId = :memberId AND accountType = 'Personal Account'")
    List<Transaction> getPersonalTransactionsByMemberId(int memberId);

    @Query("SELECT * FROM transactions WHERE memberId = :memberId AND accountType = 'Personal Savings'")
    List<Transaction> getSavingsTransactionsByMemberId(int memberId);

    @Query("SELECT * FROM transactions WHERE memberId = :memberId AND transactionId = :transactionId")
    Transaction getTransactionById(int memberId, int transactionId);
    /**
     * Ανακτά τις συναλλαγές που αφορούν την οικογένεια (Account ή Savings) για ένα μέλος.
     * @param memberId Το ID του μέλους.
     * @return Λίστα συναλλαγών που ανήκουν στην οικογενειακή δραστηριότητα.
     */
    @Query("SELECT * FROM transactions WHERE memberId = :memberId AND (accountType = 'Family Account' OR accountType = 'Family Savings')")
    List<Transaction> getFamilyTransactionsByMemberId(int memberId);

}
