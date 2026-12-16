/*
 * Nextcloud - Android Client
 *
 * SPDX-FileCopyrightText: 2026 Nextcloud GmbH and Nextcloud contributors
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */
package it.niedermann.owncloud.notes.widget.singlenote

import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.widget.ArrayAdapter
import android.widget.FrameLayout
import android.widget.ListView
import androidx.test.core.app.ApplicationProvider
import it.niedermann.owncloud.notes.R
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertSame
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class SingleNoteWidgetLayoutTest {

    @Test
    fun noteTextScrollsToWidgetEdge() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val widget = LayoutInflater.from(context).inflate(R.layout.widget_single_note, null)

        assertFalse(widget.findViewById<ListView>(R.id.single_note_widget_lv).clipToPadding)
        assertTrue(widget.clipToOutline)
    }

    @Test
    fun loadingPlaceholderIsHiddenOnceTheNoteIsShown() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val pendingIntent = PendingIntent.getActivity(context, 0, Intent(), PendingIntent.FLAG_IMMUTABLE)
        val serviceIntent = Intent(context, SingleNoteWidgetService::class.java)
        val widget = SingleNoteWidget()
            .getRemoteViews(context, pendingIntent, serviceIntent)
            .apply(context, FrameLayout(context))
        val noteList = widget.findViewById<ListView>(R.id.single_note_widget_lv)
        val placeholder = widget.findViewById<View>(R.id.widget_single_note_placeholder_tv)

        assertSame(placeholder, noteList.emptyView)

        noteList.adapter = ArrayAdapter(context, android.R.layout.simple_list_item_1, listOf("note"))

        assertEquals(View.GONE, placeholder.visibility)
        assertEquals(View.VISIBLE, noteList.visibility)
    }
}
