package com.example.familybudgetapp.Database;

import androidx.room.TypeConverter;
import java.util.ArrayList;
import java.util.List;
/**
 * Η κλάση Converters περιλαμβάνει μεθόδους μετατροπής τύπων δεδομένων
 * για τη βιβλιοθήκη Room. Επιτρέπει στη βάση δεδομένων να αποθηκεύει
 * αντικείμενα List ως String και να τα ανακτά στην αρχική τους μορφή.
 */
public class Converters {
    /**
     * Μετατρέπει μια λίστα ακεραίων σε String για αποθήκευση στη βάση.
     * @param list Η λίστα ακεραίων προς μετατροπή.
     * @return Μια συμβολοσειρά με τα στοιχεία της λίστας χωρισμένα με κόμμα.
     */
    @TypeConverter
    public static String fromIntegerList(List<Integer> list) {
        if (list == null) return null;

        StringBuilder sb = new StringBuilder();
        for (int i : list) {
            sb.append(i).append(",");
        }
        return sb.toString();
    }
    /**
     * Ανακατασκευάζει μια λίστα ακεραίων από μια συμβολοσειρά της βάσης.
     * @param data Η συμβολοσειρά που περιέχει τους ακεραίοις.
     * @return Μια λίστα με τους ακεραίους που ανακτήθηκαν.
     */
    @TypeConverter
    public static List<Integer> toIntegerList(String data) {
        if (data == null || data.isEmpty()) return new ArrayList<>();

        List<Integer> list = new ArrayList<>();
        for (String s : data.split(",")) {
            list.add(Integer.parseInt(s));
        }
        return list;
    }
}
