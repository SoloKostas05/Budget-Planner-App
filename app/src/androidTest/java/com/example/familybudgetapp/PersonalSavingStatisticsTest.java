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
 * Κλάση αυτόματων ελέγχων για την οθόνη στατιστικών προσωπικής αποταμίευσης.
 * Ελέγχει την ορθή εμφάνιση των γραφημάτων και της λίστας ιστορικού.
 */
@RunWith(AndroidJUnit4.class)
public class PersonalSavingStatisticsTest {

    @Rule
    public ActivityScenarioRule<seePersonalSavingStatistics> activityRule =
            new ActivityScenarioRule<>(seePersonalSavingStatistics.class);

    /**
     * Σκοπός: Ο έλεγχος επαληθεύει ότι το ραβδόγραμμα (BarChart) για τις 
     * αποταμιεύσεις φορτώνεται και εμφανίζεται σωστά στο UI.
     */
    @Test
    public void testBarChartVisibility() {
        onView(withId(R.id.barChart)).check(matches(isDisplayed()));
    }

    /**
     * Σκοπός: Ο έλεγχος διασφαλίζει ότι το RecyclerView που περιέχει το 
     * ιστορικό των αποταμιεύσεων είναι ορατό στον χρήστη.
     */
    @Test
    public void testHistoryRecyclerViewVisibility() {
        onView(withId(R.id.rvHistory)).check(matches(isDisplayed()));
    }
}