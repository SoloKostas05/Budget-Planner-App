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
 * Κλάση αυτόματων ελέγχων για την οθόνη στατιστικών οικογένειας.
 * Ελέγχει την ορθή απεικόνιση των γραφημάτων και των δεδομένων του κοινού λογαριασμού.
 */
@RunWith(AndroidJUnit4.class)
public class FamilyStatisticsTest {

    @Rule
    public ActivityScenarioRule<seeFamilyStatistics> activityRule =
            new ActivityScenarioRule<>(seeFamilyStatistics.class);

    /**
     * Σκοπός: Ο έλεγχος επαληθεύει ότι το ραβδόγραμμα (BarChart) εμφανίζεται 
     * κανονικά στη διεπαφή χρήστη κατά την εκκίνηση της δραστηριότητας.
     */
    @Test
    public void testBarChartIsDisplayed() {
        onView(withId(R.id.barChart)).check(matches(isDisplayed()));
    }

    /**
     * Σκοπός: Ο έλεγχος διασφαλίζει ότι η λίστα ιστορικού των οικογενειακών 
     * συναλλαγών (RecyclerView) είναι ορατή στον χρήστη.
     */
    @Test
    public void testRecyclerViewIsVisible() {
        onView(withId(R.id.rvHistoryPersonal)).check(matches(isDisplayed()));
    }
}