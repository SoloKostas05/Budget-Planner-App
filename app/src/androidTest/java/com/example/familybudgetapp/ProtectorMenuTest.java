package com.example.familybudgetapp;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.intent.Intents.intended;
import static androidx.test.espresso.intent.matcher.IntentMatchers.hasComponent;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;

import androidx.test.espresso.intent.Intents;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.After;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

/**
 * Κλάση αυτόματων ελέγχων για την οθόνη ProtectorMenu.
 * Επαληθεύει τη σωστή πλοήγηση στις ειδικές λειτουργίες του προστάτη.
 */
@RunWith(AndroidJUnit4.class)
public class ProtectorMenuTest {

    @Rule
    public ActivityScenarioRule<ProtectorMenu> activityRule =
            new ActivityScenarioRule<>(ProtectorMenu.class);

    @Before
    public void setUp() {
        Intents.init();
    }

    @After
    public void tearDown() {
        Intents.release();
    }

    /**
     * Σκοπός: Ο έλεγχος επαληθεύει ότι το κλικ στο κουμπί "Family Transactions" 
     * οδηγεί ορθά στην αντίστοιχη οθόνη διαχείρισης οικογενειακών συναλλαγών.
     */
    @Test
    public void testNavigateToFamilyTransactions() {
        onView(withId(R.id.btnFamilyTransactions)).perform(click());
        intended(hasComponent(FamilyTransaction.class.getName()));
    }

    /**
     * Σκοπός: Ο έλεγχος διασφαλίζει ότι τα ειδικά κουμπιά του προστάτη 
     * (Member Commitment, Send Request) είναι ορατά στην οθόνη.
     */
    @Test
    public void testProtectorButtonsVisibility() {
        onView(withId(R.id.btnMemberCommitment)).check(matches(isDisplayed()));
        onView(withId(R.id.btnSendRequest)).check(matches(isDisplayed()));
    }
}