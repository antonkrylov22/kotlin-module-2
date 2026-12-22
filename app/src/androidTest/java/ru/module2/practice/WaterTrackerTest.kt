package ru.module2.practice

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class WaterTrackerTest {
    @get:Rule val composeRule = createComposeRule()

    @Before
    fun openTracker() {
        composeRule.setContent { PracticeTheme { WaterTracker() } }
    }

    @Test
    fun addWaterButtonAdds250Ml() {
        composeRule.onNodeWithText("750 мл").assertIsDisplayed()
        addGlasses(1)
        composeRule.onNodeWithText("1000 мл").assertIsDisplayed()
    }

    @Test
    fun finishDayResetsWaterAndCountsSuccessfulDay() {
        addGlasses(3)
        composeRule.onNodeWithText("1500 мл").assertIsDisplayed()
        finishDay()
        composeRule.onNodeWithText("0 мл").assertIsDisplayed()
        composeRule.onNodeWithText("Дней подряд: 1").assertIsDisplayed()
    }

    @Test
    fun streakIncreasesAndResetsIfGoalIsMissed() {
        composeRule.onNodeWithText("Дней подряд: 0").assertIsDisplayed()
        addGlasses(3)
        finishDay()
        addGlasses(7)
        finishDay()
        composeRule.onNodeWithText("Дней подряд: 2").assertIsDisplayed()
        addGlasses(5)
        finishDay()
        composeRule.onNodeWithText("Дней подряд: 0").assertIsDisplayed()
        composeRule.onNodeWithText("0 мл").assertIsDisplayed()
    }

    private fun addGlasses(count: Int) {
        repeat(count) {
            composeRule.onNodeWithText("+250 мл").assertIsDisplayed().performClick()
        }
    }

    private fun finishDay() {
        composeRule.onNodeWithText("Завершить день").assertIsDisplayed().performClick()
    }
}
