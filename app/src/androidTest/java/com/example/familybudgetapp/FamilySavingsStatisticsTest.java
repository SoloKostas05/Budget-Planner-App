package com.example.familybudgetapp;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import java.util.ArrayList;

/**
 * Κλάση αυτόματων ελέγχων για την οθόνη στατιστικών οικογενειακής αποταμίευσης.
 * Επαληθεύει την ορθή φόρτωση των γραφικών στοιχείων και των δεδομένων.
 */
@RunWith(AndroidJUnit4.class)
public class FamilySavingsStatisticsTest {

    @Rule
    public ActivityScenarioRule<seeFamilySavingsStatistics> activityRule =
            new ActivityScenarioRule<>(seeFamilySavingsStatistics.class);
    @Before
    public void setUp() {
        // Δημιουργία εικονικού χρήστη με οικογένεια για να μην κρασάρει η Activity
        Member mockMember = new Member(1, "TestUser", "test@mail.com");
        Family mockFamily = new Family();
        mockFamily.setFamilyName("Test Family");
        mockMember.currentFamily = mockFamily;
        mockFamily.setFamilyHistory(new ArrayList<>());
        mockFamily.getFamilyHistory().add(new Transaction());


        // Αρχικοποίηση του Repository πριν την εκτέλεση του test
        DataRepository.setUser(mockMember);
    }
    /**
     * Σκοπός: Ο έλεγχος επαληθεύει ότι το γράφημα (BarChart) εμφανίζεται 
     * κανονικά στη διεπαφή χρήστη κατά την εκκίνηση της δραστηριότητας.
     */
    @Test
    public void testBarChartIsDisplayed() {
        onView(withId(R.id.barChart)).check(matches(isDisplayed()));
    }

    /**
     * Σκοπός: Ο έλεγχος διασφαλίζει ότι η λίστα ιστορικού συναλλαγών (RecyclerView) 
     * είναι ορατή και σωστά συνδεδεμένη στο UI.
     */
    @Test
    public void testHistoryRecyclerViewIsDisplayed() {

        onView(withId(R.id.rvHistory)).check(matches(isDisplayed()));
    }
}