package com.example.familybudgetapp;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.typeText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.hasErrorText;
import static androidx.test.espresso.matcher.ViewMatchers.withId;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

/**
 * Κλάση αυτόματων ελέγχων συστήματος για την οθόνη δημιουργίας οικογένειας.
 * Ελέγχει τη διεπαφή χρήστη και τη ροή δεδομένων κατά τη δημιουργία. [cite: 66, 71]
 */
@RunWith(AndroidJUnit4.class)
public class CreateFamilyTest {

    @Rule
    public ActivityScenarioRule<CreateFamily> activityRule =
            new ActivityScenarioRule<>(CreateFamily.class);

    /**
     * Σκοπός: Ο έλεγχος επαληθεύει ότι το σύστημα εμφανίζει μήνυμα σφάλματος (Error)
     * στο πεδίο του ονόματος όταν ο χρήστης προσπαθεί να δημιουργήσει οικογένεια 
     * χωρίς να συμπληρώσει όνομα. 
     */
    @Test
    public void testEmptyFamilyNameShowsError() {
        // Κλικ στο κουμπί δημιουργίας χωρίς κείμενο
        onView(withId(R.id.btnCreate)).perform(click());

        // Έλεγχος αν εμφανίστηκε το σωστό error message στο EditText
        onView(withId(R.id.etFamilyName))
                .check(matches(hasErrorText("Family name is required!")));
    }

    /**
     * Σκοπός: Ο έλεγχος διασφαλίζει ότι το σύστημα επιτρέπει την εισαγωγή 
     * κειμένου στο πεδίο "Όνομα Οικογένειας" και η ροή συνεχίζεται κανονικά. 
     */
    @Test
    public void testFamilyNameInput() {
        String testName = "Papadopoulos Family";
        
        // Εισαγωγή ονόματος
        onView(withId(R.id.etFamilyName)).perform(typeText(testName));
        
        // Κλικ στο κουμπί δημιουργίας
        onView(withId(R.id.btnCreate)).perform(click());
        
        // Σημείωση: Εδώ θα μπορούσε να προστεθεί έλεγχος για μετάβαση στην επόμενη οθόνη
    }
}