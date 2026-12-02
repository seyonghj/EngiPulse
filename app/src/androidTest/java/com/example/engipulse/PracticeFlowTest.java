package com.example.engipulse;

import androidx.test.espresso.Espresso;
import androidx.test.espresso.action.ViewActions;
import androidx.test.espresso.assertion.ViewAssertions;
import androidx.test.espresso.matcher.ViewMatchers;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import com.example.engipulse.ui.MainActivity;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
public class PracticeFlowTest {

    @Rule
    public ActivityScenarioRule<MainActivity> activityRule =
            new ActivityScenarioRule<>(MainActivity.class);

    @Test
    public void testNavigateToPracticeAndSelectProblem() {
        Espresso.onView(ViewMatchers.withId(R.id.navigation_practice))
                .perform(ViewActions.click());

        Espresso.onView(ViewMatchers.withText("Problem Sets & Solver"))
                .check(ViewAssertions.matches(ViewMatchers.isDisplayed()));
    }
}
