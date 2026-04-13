package com.example.familybudgetapp;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.typeText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

/**
 * Κλάση αυτόματων ελέγχων για την οθόνη SendRequest.
 * Ελέγχει τη δυνατότητα εισαγωγής στοιχείων και την αποστολή πρόσκλησης από τον προστάτη.
 */
@RunWith(AndroidJUnit4.class)
public class SendRequestTest {

    @Rule
    public ActivityScenarioRule<SendRequest> activityRule =
            new ActivityScenarioRule<>(SendRequest.class);

    /**
     * Σκοπός: Ο έλεγχος επαληθεύει ότι το πεδίο εισαγωγής ID/Username μέλους
     * και το κουμπί αποστολής εμφανίζονται σωστά στη διεπαφή χρήστη.
     */
    @Test
    public void testSendRequestViewsVisibility() {
        onView(withId(R.id.getMemberId)).check(matches(isDisplayed()));
        onView(withId(R.id.btnSend)).check(matches(isDisplayed()));
    }

    /**
     * Σκοπός: Ο έλεγχος διασφαλίζει ότι ο χρήστης μπορεί να πληκτρολογήσει 
     * το όνομα ενός μέλους και να πατήσει το κουμπί αποστολής χωρίς σφάλματα διεπαφής.
     */
    @Test
    public void testTypeMemberIdAndSend() {
        onView(withId(R.id.getMemberId)).perform(typeText("testUser123"));
        onView(withId(R.id.btnSend)).perform(click());
    }
}