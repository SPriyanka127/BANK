package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AccountTest {

    // Normal + default constructor + assertAll
    @Test
    void testDefaultConstructor() {
        Account account = new Account();

        assertAll(
                () -> assertNull(account.getName()),
                () -> assertEquals(0, account.getAccountNumber()),
                () -> assertNull(account.getPIN()),
                () -> assertEquals(0, account.getAmount())
        );
    }

    // Normal valid input
    @Test
    void testParameterizedConstructor() {
        Account account =
                new Account("Priyanka", 12345678, "1234", 500);

        assertAll(
                () -> assertEquals("Priyanka", account.getName()),
                () -> assertEquals(12345678, account.getAccountNumber()),
                () -> assertEquals("1234", account.getPIN()),
                () -> assertEquals(1500, account.getAmount())
        );
    }

    // Valid setter
    @Test
    void testSetNameWithValidValue() {
        Account account = new Account();

        account.setName("Priyanka");

        assertEquals("Priyanka", account.getName());
    }

    // Edge case: empty string
    @Test
    void testSetNameWithEmptyValue() {
        Account account = new Account();

        account.setName("");

        assertEquals("", account.getName());
    }

    // Edge case: null
    @Test
    void testSetNameWithNullValue() {
        Account account = new Account();

        account.setName(null);

        assertNull(account.getName());
    }

    // Valid account number
    @Test
    void testSetAccountNumberWithValidValue() {
        Account account = new Account();

        account.setAccountNumber(12345678);

        assertEquals(12345678, account.getAccountNumber());
    }

    // Boundary value: zero
    @Test
    void testSetAccountNumberWithZero() {
        Account account = new Account();

        account.setAccountNumber(0);

        assertEquals(0, account.getAccountNumber());
    }

    // Edge/invalid value: negative account number
    @Test
    void testSetAccountNumberWithNegativeValue() {
        Account account = new Account();

        account.setAccountNumber(-1);

        assertEquals(-1, account.getAccountNumber());
    }

    // Boundary value: maximum int
    @Test
    void testSetAccountNumberWithMaximumInteger() {
        Account account = new Account();

        account.setAccountNumber(Integer.MAX_VALUE);

        assertEquals(Integer.MAX_VALUE, account.getAccountNumber());
    }

    // Valid PIN
    @Test
    void testSetPINWithValidValue() {
        Account account = new Account();

        account.setPIN("1234");

        assertEquals("1234", account.getPIN());
    }

    // Edge case: empty PIN
    @Test
    void testSetPINWithEmptyValue() {
        Account account = new Account();

        account.setPIN("");

        assertEquals("", account.getPIN());
    }

    // Edge case: null PIN
    @Test
    void testSetPINWithNullValue() {
        Account account = new Account();

        account.setPIN(null);

        assertNull(account.getPIN());
    }

    // Valid amount
    @Test
    void testSetAmountWithValidValue() {
        Account account = new Account();

        account.setAmount(2000);

        assertEquals(2000, account.getAmount());
    }

    // Boundary value: zero
    @Test
    void testSetAmountWithZero() {
        Account account = new Account();

        account.setAmount(0);

        assertEquals(0, account.getAmount());
    }

    // Invalid value: negative amount
    @Test
    void testSetAmountWithNegativeValue() {
        Account account = new Account();

        account.setAmount(-500);

        assertEquals(-500, account.getAmount());
    }

    // Boundary/edge value: maximum double
    @Test
    void testSetAmountWithMaximumDouble() {
        Account account = new Account();

        account.setAmount(Double.MAX_VALUE);

        assertEquals(Double.MAX_VALUE, account.getAmount());
    }
}