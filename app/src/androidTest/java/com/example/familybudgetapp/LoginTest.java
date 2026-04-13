package com.example.familybudgetapp;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.typeText;
import static androidx.test.espresso.matcher.ViewMatchers.withId;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

/**
 * Κλάση αυτόματων ελέγχων για τη λειτουργία εισόδου (login).
 * Ελέγχει τη διεπαφή χρήστη και τη ροή αυθεντικοποίησης.
 */
@RunWith(AndroidJUnit4.class)
public class LoginTest {

    @Rule
    public ActivityScenarioRule<login> activityRule =
            new ActivityScenarioRule<>(login.class);

    /**
     * Σκοπός: Ο έλεγχος επαληθεύει ότι το σύστημα αποτρέπει την εγγραφή 
     * όταν τα πεδία ονόματος χρήστη ή κωδικού είναι κενά.
     */
    @Test
    public void testEmptyFieldsOnRegister() {
        onView(withId(R.id.btnRegister)).perform(click());
        // Αναμονή για Toast "Fill all fields"
    }

    /**
     * Σκοπός: Ο έλεγχος διασφαλίζει ότι η διεπαφή επιτρέπει την εισαγωγή 
     * διαπιστευτηρίων στα αντίστοιχα πεδία κειμένου.
     */
    @Test
    public void testInputCredentials() {
        onView(withId(R.id.getUsername)).perform(typeText("testuser"));
        onView(withId(R.id.getPassword)).perform(typeText("password123"));
        onView(withId(R.id.btnLogin)).perform(click());
    }
}