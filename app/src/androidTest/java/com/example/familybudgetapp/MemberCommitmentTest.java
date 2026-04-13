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
 * Κλάση αυτόματων ελέγχων για την οθόνη MemberCommitment.
 * Ελέγχει την ορθή εμφάνιση των στοιχείων της λίστας μελών.
 */
@RunWith(AndroidJUnit4.class)
public class MemberCommitmentTest {

    @Rule
    public ActivityScenarioRule<MemberCommitment> activityRule =
            new ActivityScenarioRule<>(MemberCommitment.class);

    /**
     * Σκοπός: Ο έλεγχος επαληθεύει ότι το RecyclerView που περιέχει 
     * τα μέλη της οικογένειας εμφανίζεται σωστά στην οθόνη κατά την εκκίνηση.
     */
    @Test
    public void testRecyclerViewIsDisplayed() {
        onView(withId(R.id.recyclerView)).check(matches(isDisplayed()));
    }

    /**
     * Σκοπός: Ο έλεγχος διασφαλίζει ότι τα κουμπιά πλοήγησης (Menu) 
     * είναι ορατά και προσβάσιμα από τον χρήστη.
     */
    @Test
    public void testNavigationButtonsVisible() {
        onView(withId(R.id.navMe)).check(matches(isDisplayed()));
        onView(withId(R.id.navProtector)).check(matches(isDisplayed()));
    }
}