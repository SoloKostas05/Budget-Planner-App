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
 * Κλάση αυτόματων ελέγχων για την οθόνη προσωπικών στατιστικών.
 * Ελέγχει την ορθή φόρτωση των στοιχείων του BarChart και του RecyclerView.
 */
@RunWith(AndroidJUnit4.class)
public class PersonalStatisticsTest {

    @Rule
    public ActivityScenarioRule<seePersonalStatistics> activityRule =
            new ActivityScenarioRule<>(seePersonalStatistics.class);

    /**
     * Σκοπός: Ο έλεγχος επαληθεύει ότι το δυναμικό γράφημα (BarChart) 
     * αρχικοποιείται και εμφανίζεται κανονικά στον χρήστη.
     */
    @Test
    public void testBarChartIsVisible() {
        onView(withId(R.id.barChart)).check(matches(isDisplayed()));
    }

    /**
     * Σκοπός: Ο έλεγχος διασφαλίζει ότι η λίστα προσωπικού ιστορικού 
     * (RecyclerView) φορτώνεται σωστά στη διεπαφή χρήστη.
     */
    @Test
    public void testRecyclerViewIsVisible() {
        onView(withId(R.id.rvHistoryPersonal)).check(matches(isDisplayed()));
    }
}