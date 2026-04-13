package com.example.familybudgetapp.Database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;

import com.example.familybudgetapp.Account;
import com.example.familybudgetapp.Family;
import com.example.familybudgetapp.FamilyAccount;
import com.example.familybudgetapp.Invite;
import com.example.familybudgetapp.Member;
import com.example.familybudgetapp.Transaction;
/**
 * Η κλάση AppDatabase αποτελεί το κύριο σημείο πρόσβασης στη βάση δεδομένων Room της εφαρμογής.
 * Περιλαμβάνει όλες τις οντότητες (User, Member, Account, κλπ.) και παρέχει πρόσβαση στα DAOs.
 * Υλοποιεί το πρότυπο Singleton για τη διασφάλιση μίας μόνο σύνδεσης με τη βάση.
 */
@Database(entities = {
        User.class,
        Member.class,
        Account.class,
        Transaction.class,
        Invite.class,
        Family.class,
        FamilyAccount.class
}, version = 12)
@TypeConverters({Converters.class})
public abstract class AppDatabase extends RoomDatabase {

    private static AppDatabase instance;
    public abstract UserDao userDao();
    public abstract MemberDao memberDao();
    public abstract AccountDao accountDao();
    public abstract TransactionDao transactionDao();
    public abstract InvitesDao invitesDao();
    public abstract FamilyDao familyDao();
    public abstract FamilyAccountDao familyAccountDao();



    /**
     * Επιστρέφει το μοναδικό instance της βάσης δεδομένων.
     * Εάν δεν υπάρχει, δημιουργεί μια νέα σύνδεση χρησιμοποιώντας τον Room Database Builder.
     * @param context Το Context της εφαρμογής.
     * @return Το αντικείμενο AppDatabase.
     */
    public static AppDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(
                            context.getApplicationContext(),
                            AppDatabase.class,
                            "users_db"
                    )
                    .fallbackToDestructiveMigration()
                    .allowMainThreadQueries()
                    .build();
        }
        return instance;
    }

}

