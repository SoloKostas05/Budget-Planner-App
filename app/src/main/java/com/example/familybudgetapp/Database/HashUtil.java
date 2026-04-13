package com.example.familybudgetapp.Database;

import java.security.MessageDigest;
/**
 * Η κλάση HashUtil παρέχει στατικές μεθόδους για την κρυπτογράφηση δεδομένων.
 * Χρησιμοποιείται κυρίως για τη μετατροπή των κωδικών πρόσβασης των χρηστών
 * σε μη αναστρέψιμα hashes πριν την αποθήκευσή τους στη βάση δεδομένων.
 */
public class HashUtil {
    /**
     * Μετατρέπει μια συμβολοσειρά (password) σε hash χρησιμοποιώντας τον αλγόριθμο SHA-256.
     * @param password Ο κωδικός πρόσβασης σε μορφή απλού κειμένου.
     * @return Το κρυπτογραφημένο hash σε δεκαεξαδική (hex) μορφή ή null σε περίπτωση σφάλματος.
     */
    public static String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] bytes = md.digest(password.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : bytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (Exception e) {
            return null;
        }
    }
}
