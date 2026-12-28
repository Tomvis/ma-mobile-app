package io.music_assistant.client.ui.compose.common

import android.view.View
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.core.graphics.Insets
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import kotlin.test.assertEquals

@RunWith(AndroidJUnit4::class)
class SettingsSheetInsetsTest {
    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun `content ends above the navigation bar`() {
        lateinit var sheetView: View
        composeTestRule.setContent {
            SettingsSheet(title = "Filters", stateFactory = {}, onApply = {}, onDismiss = {}) {
                sheetView = LocalView.current
                Box(Modifier.fillMaxSize().testTag(CONTENT))
            }
        }
        val bottomWithoutBar = contentBottom()

        composeTestRule.runOnIdle {
            val insets = WindowInsetsCompat.Builder()
                .setInsets(WindowInsetsCompat.Type.navigationBars(), Insets.of(0, 0, 0, NAVIGATION_BAR_PX))
                .build()
            ViewCompat.dispatchApplyWindowInsets(sheetView, insets)
        }

        assertEquals(bottomWithoutBar - NAVIGATION_BAR_PX, contentBottom())
    }

    private fun contentBottom(): Float =
        composeTestRule.onNodeWithTag(CONTENT).fetchSemanticsNode().boundsInRoot.bottom

    private companion object {
        const val CONTENT = "content"
        const val NAVIGATION_BAR_PX = 48
    }
}
