package com.example.familybudgetapp;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

/**
 * Κλάση αυτόματων ελέγχων συστήματος για την οθόνη RequestsRecieved.
 * Ελέγχει την ορθή εμφάνιση της λίστας αιτημάτων και των στοιχείων πλοήγησης. [cite: 71]
 */
@RunWith(AndroidJUnit4.class)
public class RequestsRecievedTest {

    @Rule
    public ActivityScenarioRule<RequestsRecieved> activityRule =
            new ActivityScenarioRule<>(RequestsRecieved.class);

    /**
     * Σκοπός: Ο έλεγχος επαληθεύει ότι το RecyclerView που περιέχει 
     * τις προσκλήσεις εμφανίζεται κανονικά στην οθόνη του χρήστη. [cite: 71]
     */
    @Test
    public void testRecyclerViewIsVisible() {
        onView(withId(R.id.recyclerView)).check(matches(isDisplayed()));
    }

    /**
     * Σκοπός: Ο έλεγχος διασφαλίζει ότι το κουμπί αποσύνδεσης (logout) 
     * είναι ορατό και προσβάσιμο στη διεπαφή χρήστη. [cite: 71]
     */
    @Test
    public void testLogoutButtonIsVisible() {
        onView(withId(R.id.btnLogout)).check(matches(isDisplayed()));
    }
}