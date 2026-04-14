package com.example.fooddeliveryapp.util

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ValidatorsTest {

    @Test
    fun isValidEmail_withValidEmail_returnsTrue() {
        assertTrue(Validators.isValidEmail("test@example.com"))
        assertTrue(Validators.isValidEmail("user.name+tag@domain.co"))
        assertTrue(Validators.isValidEmail("a@b.cd"))
    }

    @Test
    fun isValidEmail_withInvalidEmail_returnsFalse() {
        assertFalse(Validators.isValidEmail(""))
        assertFalse(Validators.isValidEmail("  "))
        assertFalse(Validators.isValidEmail("notanemail"))
        assertFalse(Validators.isValidEmail("@domain.com"))
        assertFalse(Validators.isValidEmail("user@"))
        assertFalse(Validators.isValidEmail("user@.com"))
    }

    @Test
    fun isValidPassword_withStrongPassword_returnsTrue() {
        assertTrue(Validators.isValidPassword("Password1"))
        assertTrue(Validators.isValidPassword("AbCdEf12"))
        assertTrue(Validators.isValidPassword("MyP@ssw0rd"))
    }

    @Test
    fun isValidPassword_withWeakPassword_returnsFalse() {
        assertFalse(Validators.isValidPassword("short"))
        assertFalse(Validators.isValidPassword("alllowercase1"))
        assertFalse(Validators.isValidPassword("ALLUPPERCASE1"))
        assertFalse(Validators.isValidPassword("NoDigitsHere"))
        assertFalse(Validators.isValidPassword("12345678"))
    }

    @Test
    fun getPasswordStrength_returnsCorrectLevel() {
        assertEquals(PasswordStrength.WEAK, Validators.getPasswordStrength("ab"))
        assertEquals(PasswordStrength.WEAK, Validators.getPasswordStrength("abcdef"))
        assertEquals(PasswordStrength.MEDIUM, Validators.getPasswordStrength("Abcdef12"))
        assertEquals(PasswordStrength.STRONG, Validators.getPasswordStrength("MyP@ssw0rd!"))
    }

    @Test
    fun isValidPhone_withValidPhone_returnsTrue() {
        assertTrue(Validators.isValidPhone("1234567890"))
        assertTrue(Validators.isValidPhone("+1-234-567-8901"))
        assertTrue(Validators.isValidPhone("(555) 123-4567"))
    }

    @Test
    fun isValidPhone_withInvalidPhone_returnsFalse() {
        assertFalse(Validators.isValidPhone("123"))
        assertFalse(Validators.isValidPhone(""))
        assertFalse(Validators.isValidPhone("abcdefghij"))
    }

    @Test
    fun isValidName_withValidName_returnsTrue() {
        assertTrue(Validators.isValidName("John"))
        assertTrue(Validators.isValidName("Jo"))
    }

    @Test
    fun isValidName_withInvalidName_returnsFalse() {
        assertFalse(Validators.isValidName(""))
        assertFalse(Validators.isValidName(" "))
        assertFalse(Validators.isValidName("J"))
    }

    @Test
    fun isValidZipCode_withValidZip_returnsTrue() {
        assertTrue(Validators.isValidZipCode("12345"))
        assertTrue(Validators.isValidZipCode("12345-6789"))
    }

    @Test
    fun isValidZipCode_withInvalidZip_returnsFalse() {
        assertFalse(Validators.isValidZipCode("123"))
        assertFalse(Validators.isValidZipCode("abcde"))
        assertFalse(Validators.isValidZipCode("12345-"))
    }
}
