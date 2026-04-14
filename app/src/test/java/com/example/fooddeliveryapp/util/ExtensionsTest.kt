package com.example.fooddeliveryapp.util

import org.junit.Assert.assertEquals
import org.junit.Test

class ExtensionsTest {

    @Test
    fun toCurrencyString_withWholeAmount_formatsCorrectly() {
        assertEquals("$10.00", 1000.toCurrencyString())
        assertEquals("$0.00", 0.toCurrencyString())
        assertEquals("$25.00", 2500.toCurrencyString())
    }

    @Test
    fun toCurrencyString_withCents_formatsCorrectly() {
        assertEquals("$10.99", 1099.toCurrencyString())
        assertEquals("$0.01", 1.toCurrencyString())
        assertEquals("$0.50", 50.toCurrencyString())
        assertEquals("$2.99", 299.toCurrencyString())
    }

    @Test
    fun toFormattedDate_formatsCorrectly() {
        val timestamp = 1700000000000L
        val result = timestamp.toFormattedDate()
        assertEquals(true, result.isNotBlank())
        assertEquals(true, result.contains("2023"))
    }

    @Test
    fun toFormattedDateTime_containsTimeComponent() {
        val timestamp = 1700000000000L
        val result = timestamp.toFormattedDateTime()
        assertEquals(true, result.contains("at"))
    }

    @Test
    fun toRelativeTime_justNow() {
        val now = System.currentTimeMillis()
        assertEquals("Just now", now.toRelativeTime())
    }

    @Test
    fun toRelativeTime_minutesAgo() {
        val fiveMinutesAgo = System.currentTimeMillis() - 5 * 60 * 1000
        val result = fiveMinutesAgo.toRelativeTime()
        assertEquals(true, result.contains("m ago"))
    }

    @Test
    fun toRelativeTime_hoursAgo() {
        val twoHoursAgo = System.currentTimeMillis() - 2 * 60 * 60 * 1000
        val result = twoHoursAgo.toRelativeTime()
        assertEquals(true, result.contains("h ago"))
    }

    @Test
    fun toRelativeTime_daysAgo() {
        val threeDaysAgo = System.currentTimeMillis() - 3 * 24 * 60 * 60 * 1000
        val result = threeDaysAgo.toRelativeTime()
        assertEquals(true, result.contains("d ago"))
    }

    @Test
    fun capitalizeWords_capitalizesSingleWord() {
        assertEquals("Hello", "hello".capitalizeWords())
    }

    @Test
    fun capitalizeWords_capitalizesMultipleWords() {
        assertEquals("Hello World", "hello world".capitalizeWords())
    }

    @Test
    fun capitalizeWords_handlesAlreadyCapitalized() {
        assertEquals("Hello World", "Hello World".capitalizeWords())
    }

    @Test
    fun capitalizeWords_handlesEmptyString() {
        assertEquals("", "".capitalizeWords())
    }
}
