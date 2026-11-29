package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.PsychologyBookPartOne
import com.example.data.PsychologyBookPartThree
import com.example.data.PsychologyBookPartTwo
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

    @Test
    fun `read string from context`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("Zehn Nama", appName)
    }

    @Test
    fun `book contains twelve complete chapters`() {
        val chapters =
            PsychologyBookPartOne.chapters +
                PsychologyBookPartTwo.chapters +
                PsychologyBookPartThree.chapters
        assertEquals(12, chapters.size)
        assertTrue(chapters.all { it.sections.isNotEmpty() && it.keyTakeaways.isNotEmpty() })
    }
}
