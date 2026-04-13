package com.example.familybudgetapp;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.intent.Intents.intended;
import static androidx.test.espresso.intent.matcher.IntentMatchers.hasComponent;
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
 * Κλάση αυτόματων ελέγχων για την οθόνη NotInFamily.
 * Ελέγχει τη σωστή λειτουργία των κουμπιών πλοήγησης και της μετάβασης στη δημιουργία οικογένειας.
 */
@RunWith(AndroidJUnit4.class)
public class NotInFamilyTest {

    @Rule
    public ActivityScenarioRule<NotInFamily> activityRule =
            new ActivityScenarioRule<>(NotInFamily.class);

    @Before
    public void setUp() {
        Intents.init();
    }

    @After
    public void tearDown() {
        Intents.release();
    }

    /**
     * Σκοπός: Ο έλεγχος επαληθεύει ότι το κλικ στο κουμπί "Create Family" 
     * οδηγεί τον χρήστη στην αντίστοιχη οθόνη CreateFamily.
     */
    @Test
    public void testNavigateToCreateFamily() {
        onView(withId(R.id.btnCreateFamily)).perform(click());
        intended(hasComponent(CreateFamily.class.getName()));
    }

    /**
     * Σκοπός: Ο έλεγχος διασφαλίζει ότι η πλοήγηση προς την οθόνη προσωπικών 
     * στοιχείων (personal) λειτουργεί ορθά μέσω του μενού.
     */
    @Test
    public void testNavigateToPersonal() {
        onView(withId(R.id.navMe)).perform(click());
        intended(hasComponent(personal.class.getName()));
    }
}