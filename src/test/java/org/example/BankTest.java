package org.example;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;

class BankTest {

    private final InputStream originalSystemIn = System.in;

    // Provides keyboard input to methods that use Scanner(System.in)
    private void provideInput(String input) {
        System.setIn(new ByteArrayInputStream(input.getBytes()));
    }

    // Restore System.in after every test
    @AfterEach
    void restoreSystemIn() {
        System.setIn(originalSystemIn);
    }

    // ---------------------------------------------------------
    // addNewRecord()
    // ---------------------------------------------------------

    @Test
    void testAddNewRecordWithValidInput() {
        Bank bank = new Bank();

        provideInput("Priyanka\n12345678\n1234\n500\n");

        bank.addNewRecord();

        assertEquals(1, bank.AL.size());

        Account account = bank.AL.get(0);

        assertAll(
                () -> assertEquals("Priyanka", account.getName()),
                () -> assertEquals(12345678, account.getAccountNumber()),
                () -> assertEquals("1234", account.getPIN()),
                () -> assertEquals(1500, account.getAmount())
        );
    }

    @Test
    void testAddNewRecordWithZeroAdditionalAmount() {
        Bank bank = new Bank();

        provideInput("Test User\n12345678\n0000\n0\n");

        bank.addNewRecord();

        assertEquals(1, bank.AL.size());
        assertEquals(1000, bank.AL.get(0).getAmount());
    }

    @Test
    void testAddNewRecordWithNegativeAmount() {
        Bank bank = new Bank();

        provideInput("Test User\n12345678\n0000\n-500\n");

        bank.addNewRecord();

        assertEquals(1, bank.AL.size());

        // Current program accepts the negative value.
        // This test documents the current behaviour.
        assertEquals(500, bank.AL.get(0).getAmount());
    }

    // ---------------------------------------------------------
    // withdraw()
    // ---------------------------------------------------------

    @Test
    void testWithdrawWithSufficientBalance() {
        Bank bank = new Bank();

        Account account =
                new Account("Priyanka", 12345678, "1234", 500);
        bank.AL.add(account);

        provideInput("12345678\n1234\n300\n");

        bank.withdraw();

        assertEquals(1200, account.getAmount());
    }

    @Test
    void testWithdrawUsingEntireBalance() {
        Bank bank = new Bank();

        Account account =
                new Account("Priyanka", 12345678, "1234", 500);
        bank.AL.add(account);

        provideInput("12345678\n1234\n1500\n");

        bank.withdraw();

        assertEquals(0, account.getAmount());
    }

    @Test
    void testWithdrawWithInsufficientBalance() {
        Bank bank = new Bank();

        Account account =
                new Account("Priyanka", 12345678, "1234", 500);
        bank.AL.add(account);

        provideInput("12345678\n1234\n2000\n");

        bank.withdraw();

        assertEquals(1500, account.getAmount());
    }

    @Test
    void testWithdrawWithAccountNotFound() {
        Bank bank = new Bank();

        Account account =
                new Account("Priyanka", 12345678, "1234", 500);
        bank.AL.add(account);

        provideInput("99999999\n1234\n100\n");

        bank.withdraw();

        assertEquals(1500, account.getAmount());
    }

    @Test
    void testWithdrawWithIncorrectPIN() {
        Bank bank = new Bank();

        Account account =
                new Account("Priyanka", 12345678, "1234", 500);
        bank.AL.add(account);

        provideInput("12345678\n9999\n100\n");

        bank.withdraw();

        assertEquals(1500, account.getAmount());
    }

    @Test
    void testWithdrawWithNegativeAmount() {
        Bank bank = new Bank();

        Account account =
                new Account("Priyanka", 12345678, "1234", 500);
        bank.AL.add(account);

        provideInput("12345678\n1234\n-500\n");

        bank.withdraw();

        // Current implementation increases the balance.
        assertEquals(2000, account.getAmount());
    }

    // ---------------------------------------------------------
    // transfer()
    // ---------------------------------------------------------

    @Test
    void testTransferWithSufficientBalance() {
        Bank bank = new Bank();

        Account sender =
                new Account("Sender", 11111111, "1111", 500);

        Account receiver =
                new Account("Receiver", 22222222, "2222", 200);

        bank.AL.add(sender);
        bank.AL.add(receiver);

        provideInput("11111111\n1111\n22222222\n300\n");

        bank.transfer();

        assertAll(
                () -> assertEquals(1200, sender.getAmount()),
                () -> assertEquals(1500, receiver.getAmount())
        );
    }

    @Test
    void testTransferUsingEntireSenderBalance() {
        Bank bank = new Bank();

        Account sender =
                new Account("Sender", 11111111, "1111", 500);

        Account receiver =
                new Account("Receiver", 22222222, "2222", 200);

        bank.AL.add(sender);
        bank.AL.add(receiver);

        provideInput("11111111\n1111\n22222222\n1500\n");

        bank.transfer();

        assertAll(
                () -> assertEquals(0, sender.getAmount()),
                () -> assertEquals(2700, receiver.getAmount())
        );
    }

    @Test
    void testTransferWithInsufficientBalance() {
        Bank bank = new Bank();

        Account sender =
                new Account("Sender", 11111111, "1111", 500);

        Account receiver =
                new Account("Receiver", 22222222, "2222", 200);

        bank.AL.add(sender);
        bank.AL.add(receiver);

        provideInput("11111111\n1111\n22222222\n2000\n");

        bank.transfer();

        assertAll(
                () -> assertEquals(1500, sender.getAmount()),
                () -> assertEquals(1200, receiver.getAmount())
        );
    }

    @Test
    void testTransferWhenSenderAccountNotFound() {
        Bank bank = new Bank();

        Account receiver =
                new Account("Receiver", 22222222, "2222", 200);

        bank.AL.add(receiver);

        provideInput("99999999\n9999\n22222222\n300\n");

        bank.transfer();

        assertEquals(1200, receiver.getAmount());
    }

    @Test
    void testTransferWhenReceiverAccountNotFound() {
        Bank bank = new Bank();

        Account sender =
                new Account("Sender", 11111111, "1111", 500);

        bank.AL.add(sender);

        provideInput("11111111\n1111\n99999999\n300\n");

        bank.transfer();

        assertEquals(1500, sender.getAmount());
    }

    @Test
    void testTransferWithIncorrectSenderPIN() {
        Bank bank = new Bank();

        Account sender =
                new Account("Sender", 11111111, "1111", 500);

        Account receiver =
                new Account("Receiver", 22222222, "2222", 200);

        bank.AL.add(sender);
        bank.AL.add(receiver);

        provideInput("11111111\n9999\n22222222\n300\n");

        bank.transfer();

        assertAll(
                () -> assertEquals(1500, sender.getAmount()),
                () -> assertEquals(1200, receiver.getAmount())
        );
    }

    @Test
    void testTransferWithNegativeAmount() {
        Bank bank = new Bank();

        Account sender =
                new Account("Sender", 11111111, "1111", 500);

        Account receiver =
                new Account("Receiver", 22222222, "2222", 200);

        bank.AL.add(sender);
        bank.AL.add(receiver);

        provideInput("11111111\n1111\n22222222\n-300\n");

        bank.transfer();

        // Current implementation accepts the negative value.
        assertAll(
                () -> assertEquals(1800, sender.getAmount()),
                () -> assertEquals(900, receiver.getAmount())
        );
    }

    // ---------------------------------------------------------
    // print()
    // ---------------------------------------------------------

    @Test
    void testPrintWithAccounts() {
        Bank bank = new Bank();

        Account account =
                new Account("Priyanka", 12345678, "1234", 500);

        bank.AL.add(account);

        assertDoesNotThrow(bank::print);
    }

    @Test
    void testPrintWithNoAccounts() {
        Bank bank = new Bank();

        assertDoesNotThrow(bank::print);
    }

    // ---------------------------------------------------------
    // save()
    // ---------------------------------------------------------

    @Test
    void testSaveWithAccounts() {
        Bank bank = new Bank();

        Account account =
                new Account("Priyanka", 12345678, "1234", 500);

        bank.AL.add(account);

        assertDoesNotThrow(bank::save);

        File file = new File("BankRecord.txt");
        assertTrue(file.exists());

        // Clean up test-created file
        if (file.exists()) {
            file.delete();
        }
    }

    @Test
    void testSaveWithNoAccounts() {
        Bank bank = new Bank();

        assertDoesNotThrow(bank::save);

        File file = new File("BankRecord.txt");

        if (file.exists()) {
            file.delete();
        }
    }


    @Test
    void testSaveWhenSerializationFails() {
        Bank bank = new Bank();

        // Add a non-serializable object to the Account list.
        // This forces writeObject() to throw an exception.
        @SuppressWarnings("rawtypes")
        ArrayList rawList = bank.AL;

        rawList.add(new Object());

        // save() catches the exception internally.
        assertDoesNotThrow(bank::save);

        File file = new File("BankRecord.txt");
        if (file.exists()) {
            file.delete();
        }
    }

    // ---------------------------------------------------------
    // load()
    // ---------------------------------------------------------

    @Test
    void testLoadWithSavedAccount() {
        Bank bank = new Bank();

        Account account =
                new Account("Priyanka", 12345678, "1234", 500);

        bank.AL.add(account);

        bank.save();

        Bank loadedBank = new Bank();
        loadedBank.load();

        assertEquals(1, loadedBank.AL.size());

        Account loadedAccount = loadedBank.AL.get(0);

        assertAll(
                () -> assertEquals("Priyanka", loadedAccount.getName()),
                () -> assertEquals(12345678,
                        loadedAccount.getAccountNumber()),
                () -> assertEquals("1234", loadedAccount.getPIN()),
                () -> assertEquals(1500, loadedAccount.getAmount())
        );

        File file = new File("BankRecord.txt");
        if (file.exists()) {
            file.delete();
        }
    }

    @Test
    void testLoadWhenFileDoesNotExist() {
        File file = new File("BankRecord.txt");

        if (file.exists()) {
            file.delete();
        }

        Bank bank = new Bank();

        assertDoesNotThrow(bank::load);
        assertTrue(bank.AL.isEmpty());
    }

    @Test
    void testLoadWithNullAccount() throws Exception {
        File file = new File("BankRecord.txt");

        try (java.io.FileOutputStream fos =
                     new java.io.FileOutputStream(file);
             java.io.ObjectOutputStream out =
                     new java.io.ObjectOutputStream(fos)) {

            Account account =
                    new Account("Priyanka", 12345678, "1234", 500);

            out.writeObject(account);
            out.writeObject(null);
        }

        Bank bank = new Bank();

        bank.load();

        assertEquals(1, bank.AL.size());

        Account loadedAccount = bank.AL.get(0);

        assertAll(
                () -> assertEquals("Priyanka", loadedAccount.getName()),
                () -> assertEquals(12345678, loadedAccount.getAccountNumber()),
                () -> assertEquals("1234", loadedAccount.getPIN()),
                () -> assertEquals(1500, loadedAccount.getAmount())
        );

        if (file.exists()) {
            file.delete();
        }
    }

}

