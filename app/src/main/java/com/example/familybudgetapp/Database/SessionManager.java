package com.example.familybudgetapp.Database;

import android.content.Context;
import android.content.SharedPreferences;

import com.example.familybudgetapp.DataRepository;
import com.example.familybudgetapp.Family;
import com.example.familybudgetapp.FamilyAccount;
import com.example.familybudgetapp.Invite;
import com.example.familybudgetapp.Member;
import com.example.familybudgetapp.Transaction;
/**
 * Η κλάση SessionManager διαχειρίζεται τη συνεδρία του χρήστη χρησιμοποιώντας SharedPreferences.
 * Επιπλέον, αναλαμβάνει τον μαζικό συγχρονισμό και την ενημέρωση της βάσης δεδομένων (AppDatabase)
 * για όλες τις αλλαγές σε λογαριασμούς, μέλη και συναλλαγές κατά την έξοδο από την εφαρμογή.
 */
public class SessionManager {

    private static final String PREF_NAME = "session";
    private static final String USER_ID = "user_id";
    /**
     * Αποθηκεύει το ID του χρήστη στις προτιμήσεις της εφαρμογής για τη διατήρηση της σύνδεσης.
     * @param context Το Context της εφαρμογής.
     * @param userId Το αναγνωριστικό του χρήστη προς αποθήκευση.
     */
    public static void saveUser(Context context, int userId) {
        SharedPreferences prefs =
                context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        prefs.edit().putInt(USER_ID, userId).apply();
    }

    public static int getUser(Context context) {
        SharedPreferences prefs =
                context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        return prefs.getInt(USER_ID, -1);
    }
    /**
     * Εκτελεί την έξοδο του χρήστη, διασφαλίζοντας ότι όλα τα τρέχοντα δεδομένα
     * (προσωπικοί/οικογενειακοί λογαριασμοί και ιστορικό συναλλαγών)
     * ενημερώνονται στη βάση δεδομένων πριν καθαριστεί η συνεδρία.
     * @param context Το Context της εφαρμογής.
     */
    public static void logout(Context context) {
        AppDatabase db = AppDatabase.getInstance(context);
        Member member = DataRepository.getUser();
        Family family = member.getFamily();
        db.accountDao().update(DataRepository.getUser().personalAccount);
        db.accountDao().update(DataRepository.getUser().savingsAccount);
        if(family != null) {
            db.familyAccountDao().update(family.FamilyAccount);
            db.familyAccountDao().update(family.getFamilySavingsAccount());
            if(DataRepository.getUser().getFamily() != null && DataRepository.getUser().getFamily().getFamilyHistory() != null) {
                for (Transaction t : DataRepository.getUser().getFamily().getFamilyHistory()) {
                    if(db.transactionDao().getTransactionById(DataRepository.getUser().getFamily().getProtector().getMemberId(), t.getTransactionId()) == null) db.transactionDao().insert(t);
                }
            }
        }
        if(!DataRepository.getUser().personalHistory.isEmpty()){
        for (Transaction t : DataRepository.getUser().personalHistory) {
            if(db.transactionDao().getTransactionById(DataRepository.getUser().getMemberId(), t.getTransactionId()) == null) db.transactionDao().insert(t);
        }}
        if(!DataRepository.getUser().savingsHistory.isEmpty()){
        for (Transaction t : DataRepository.getUser().savingsHistory) {
            if(db.transactionDao().getTransactionById(DataRepository.getUser().getMemberId(), t.getTransactionId()) == null) db.transactionDao().insert(t);
        }}


        db.familyDao().update(DataRepository.getUser().getFamily());
        db.memberDao().update(DataRepository.getUser());
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
                .edit().clear().apply();
    }

}
