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
 * Κλάση αυτόματων ελέγχων για την οθόνη δήλωσης συναλλαγών (declareTransaction).
 * Ελέγχει την ορθή λειτουργία της διεπαφής και την επικύρωση των δεδομένων εισόδου.
 */
@RunWith(AndroidJUnit4.class)
public class declareTransactionTest {

    @Rule
    public ActivityScenarioRule<declareTransaction> activityRule =
            new ActivityScenarioRule<>(declareTransaction.class);

    /**
     * Σκοπός: Ο έλεγχος επαληθεύει ότι αν ο χρήστης δεν εισάγει ποσό (amount),
     * το σύστημα εμφανίζει κατάλληλο μήνυμα σφάλματος στο πεδίο.
     */
    @Test
    public void testEmptyAmountShowsError() {
        // Κλικ στο κουμπί κατάθεσης χωρίς να έχει εισαχθεί ποσό
        onView(withId(R.id.btnDeposit)).perform(click());

        // Έλεγχος για την εμφάνιση του σφάλματος
        onView(withId(R.id.etAmount))
                .check(matches(hasErrorText("Please enter amount")));
    }

    /**
     * Σκοπός: Ο έλεγχος διασφαλίζει ότι η διεπαφή επιτρέπει την εισαγωγή 
     * ποσού και αιτιολογίας συναλλαγής από τον χρήστη.
     */
    @Test
    public void testInputTransactionDetails() {
        onView(withId(R.id.etAmount)).perform(typeText("50.0"));
        onView(withId(R.id.etReason)).perform(typeText("Grocery shopping"));
        
        // Ο έλεγχος ολοκληρώνεται αν η εισαγωγή γίνει χωρίς κρασαρίσματα
    }
}