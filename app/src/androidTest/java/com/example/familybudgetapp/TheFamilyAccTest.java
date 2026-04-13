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
 * Κλάση αυτόματων ελέγχων για την οθόνη του Οικογενειακού Λογαριασμού (TheFamilyAcc).
 * Επαληθεύει την ορθή εμφάνιση των υπολοίπων και τη λειτουργία πλοήγησης.
 */
@RunWith(AndroidJUnit4.class)
public class TheFamilyAccTest {

    @Rule
    public ActivityScenarioRule<TheFamilyAcc> activityRule =
            new ActivityScenarioRule<>(TheFamilyAcc.class);

    @Before
    public void setUp() {
        Intents.init();
    }

    @After
    public void tearDown() {
        Intents.release();
    }

    /**
     * Σκοπός: Ο έλεγχος επαληθεύει ότι τα πεδία εμφάνισης του κοινού υπολοίπου 
     * και των οικογενειακών αποταμιεύσεων είναι ορατά κατά την εκκίνηση της οθόνης.
     */
    @Test
    public void testFamilyBalancesVisibility() {
        onView(withId(R.id.tvBalance)).check(matches(isDisplayed()));
        onView(withId(R.id.tvSavings)).check(matches(isDisplayed()));
    }

    /**
     * Σκοπός: Ο έλεγχος διασφαλίζει ότι το πάτημα του κουμπιού "See More" για τις 
     * στατιστικές αποταμίευσης οδηγεί στην ορθή οθόνη (seeFamilySavingsStatistics).
     */
    @Test
    public void testNavigateToFamilySavingsStatistics() {
        onView(withId(R.id.btnSeeMorePersonalSavings)).perform(click());
        intended(hasComponent(seeFamilySavingsStatistics.class.getName()));
    }
}