package by.alexandr7035.banking.pages

import androidx.compose.ui.test.junit4.ComposeTestRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick

class OnboardingPage(private val composeTestRule: ComposeTestRule) {

    fun skipOnboarding() {
        composeTestRule.onNodeWithTag("onboarding_skip").performClick()
    }

    fun clickOnLoginNowButton() {
        composeTestRule.onNodeWithTag("onboarding_login_now").performClick()
    }
}
