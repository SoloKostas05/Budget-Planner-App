package com.example.familybudgetapp;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

/**
 * Κλάση αυτόματων ελέγχων για την οθόνη Personal.
 * Ελέγχει την ορθή εμφάνιση των υπολοίπων και των στοιχείων του μενού.
 */
@RunWith(AndroidJUnit4.class)
public class PersonalTest {

    @Rule
    public ActivityScenarioRule<personal> activityRule =
            new ActivityScenarioRule<>(personal.class);

    /**
     * Σκοπός: Ο έλεγχος επαληθεύει ότι τα TextViews για το υπόλοιπο (balance)
     * και τις αποταμιεύσεις (savings) εμφανίζονται σωστά στην οθόνη.
     */
    @Test
    public void testBalanceViewsVisibility() {
        onView(withId(R.id.tvBalance)).check(matches(isDisplayed()));
        onView(withId(R.id.tvSavings)).check(matches(isDisplayed()));
    }

    /**
     * Σκοπός: Ο έλεγχος διασφαλίζει ότι τα κουμπιά πλοήγησης για τις στατιστικές
     * αναφορές είναι προσβάσιμα από τον χρήστη.
     */
    @Test
    public void testStatisticsButtonsVisibility() {
        onView(withId(R.id.btnSeeMorePersonal)).check(matches(isDisplayed()));
        onView(withId(R.id.btnSeeMorePersonalSavings)).check(matches(isDisplayed()));
    }
}