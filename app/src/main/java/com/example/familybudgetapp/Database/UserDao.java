package com.example.familybudgetapp.Database;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.familybudgetapp.Member;

import java.util.List;
/**
 * Το interface UserDao παρέχει τις μεθόδους πρόσβασης στα δεδομένα για τον πίνακα "users".
 * Περιλαμβάνει τη βασική λειτουργία εισαγωγής χρήστη, την ανάκτηση βάσει username
 * για τη διαδικασία login, καθώς και τη σύνδεση (join) με τον πίνακα Member
 * για την ανάκτηση των προσωπικών στοιχείων του συνδεδεμένου μέλους.
 */
@Dao
public interface UserDao {
    /**
     * Εισάγει έναν νέο χρήστη στη βάση δεδομένων.
     * @param user Το αντικείμενο User με το username και το password hash.
     */
    @Insert
    void insert(User user);
    /**
     * Αναζητά έναν χρήστη βάσει του ονόματος χρήστη (username).
     * Χρησιμοποιείται κατά την αυθεντικοποίηση για την επαλήθευση του κωδικού.
     * @param username Το όνομα χρήστη προς αναζήτηση.
     * @return Το αντικείμενο User ή null αν δεν βρεθεί.
     */
    @Query("SELECT * FROM users WHERE username = :username LIMIT 1")
    User getUser(String username);

    @Query("SELECT * FROM users")
    List<User> getAllUsers();
    /**
     * Ανακτά τα στοιχεία του μέλους (Member) που συνδέεται με έναν συγκεκριμένο λογαριασμό χρήστη.
     * Εκτελεί εσωτερική σύζευξη (INNER JOIN) μεταξύ των πινάκων Member και users.
     * @param username Το όνομα χρήστη.
     * @return Το αντικείμενο Member που αντιστοιχεί στον χρήστη.
     */
    @Query("SELECT Member.* FROM Member " +
            "INNER JOIN users ON Member.memberId = users.memberId " +
            "WHERE users.username = :username LIMIT 1")
    Member getMemberByUsername(String username);
}
