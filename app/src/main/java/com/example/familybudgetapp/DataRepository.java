package com.example.familybudgetapp;

import java.util.List;
/**
 * Το DataRepository λειτουργεί ως κεντρικό σημείο πρόσβασης στα δεδομένα
 * του συνδεδεμένου χρήστη κατά τη διάρκεια της τρέχουσας συνεδρίας.
 * Αποθηκεύει το αντικείμενο Member για να είναι διαθέσιμο σε όλες τις Activities.
 */
public class DataRepository {
    private static Member user;
    /**
     * Επιστρέφει το μέλος που είναι συνδεδεμένο στην εφαρμογή.
     * @return Το αντικείμενο Member του τρέχοντος χρήστη.
     */
    public static Member getUser(){
        return user;
    }
    /**
     * Ορίζει τον τρέχοντα χρήστη μετά από επιτυχημένο login.
     * @param member Το μέλος που συνδέθηκε.
     */
    public static void setUser(Member user){
        DataRepository.user = user;
    }

}
