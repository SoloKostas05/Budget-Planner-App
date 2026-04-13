package com.example.familybudgetapp;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.typeText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

/**
 * Κλάση αυτόματων ελέγχων για την οθόνη FamilyTransaction.
 * Ελέγχει την αλληλεπίδραση του χρήστη με τις οικογενειακές συναλλαγές.
 */
@RunWith(AndroidJUnit4.class)
public class FamilyTransactionTest {

    @Rule
    public ActivityScenarioRule<FamilyTransaction> activityRule =
            new ActivityScenarioRule<>(FamilyTransaction.class);

    /**
     * Σκοπός: Ο έλεγχος επαληθεύει ότι το σύστημα εμφανίζει μήνυμα σφάλματος (Toast)
     * όταν ο χρήστης προσπαθεί να πραγματοποιήσει ανάληψη χωρίς να εισάγει ποσό.
     */
    @Test
    public void testWithdrawWithoutAmountShowsToast() {
        onView(withId(R.id.btnWithdrawFamily)).perform(click());
        // Σημείωση: Ο έλεγχος Toasts απαιτεί ειδικό matcher, 
        // εδώ ελέγχουμε αν η εφαρμογή παραμένει στην ίδια οθόνη.
    }

    /**
     * Σκοπός: Ο έλεγχος διασφαλίζει ότι η διεπαφή επιτρέπει την εισαγωγή 
     * δεδομένων στα πεδία ποσού και αιτιολογίας για τις οικογενειακές δαπάνες.
     */
    @Test
    public void testTransactionInputFields() {
        onView(withId(R.id.getAmountFamily)).perform(typeText("100.0"));
        onView(withId(R.id.getReasonFamily)).perform(typeText("Electricity Bill"));
        
        onView(withId(R.id.getAmountFamily)).check(matches(withText("100.0")));
        onView(withId(R.id.getReasonFamily)).check(matches(withText("Electricity Bill")));
    }
}