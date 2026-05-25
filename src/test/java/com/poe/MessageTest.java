package com.poe;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MessageTest {

    @Test
    void testCheckMessageLength_Valid() {
        Message msg = new Message();
        assertEquals("Message ready to send.", msg.checkMessageLength("Short message"));
        assertEquals("Message ready to send.", msg.checkMessageLength("a".repeat(250)));
    }

    @Test
    void testCheckMessageLength_TooLong() {
        Message msg = new Message();
        String result = msg.checkMessageLength("a".repeat(251));
        assertTrue(result.contains("exceeds 250 characters"));
    }

    @Test
    void testCheckRecipientCell_Valid() {
        Message msg = new Message();
        assertEquals("Cell phone number successfully captured.",
                msg.checkRecipientCell("+27721234567"));
    }

    @Test
    void testCheckRecipientCell_Invalid() {
        Message msg = new Message();
        String expected = "Cell phone number is incorrectly formatted or does not contain an international code.";
        assertEquals(expected, msg.checkRecipientCell("27721234567"));  // missing +
    }

    @Test
    void testCreateMessageHash_Valid() {
        Message msg = new Message();
        String hash = msg.createMessageHash("1234567890", 0, "Hello World");
        assertEquals("12:0:HELLOWORLD", hash);
    }

    @Test
    void testCreateMessageHash_SingleWord() {
        Message msg = new Message();
        String hash = msg.createMessageHash("1234567890", 1, "Hello");
        assertEquals("12:1:HELLOHELLO", hash);
    }

    @Test
    void testCreateMessageHash_Invalid() {
        Message msg = new Message();
        assertEquals("00:0:INVALID", msg.createMessageHash(null, 0, "Hello"));
        assertEquals("00:0:INVALID", msg.createMessageHash("1234567890", 0, null));
    }

    @Test
    void testSendMessage() {
        Message msg = new Message();

        assertEquals("Message successfully sent.", msg.sendMessage(1));
        assertEquals("Sent", msg.getDeliveryStatus());

        assertEquals("Press 0 to delete the message.", msg.sendMessage(2));
        assertEquals("Discarded", msg.getDeliveryStatus());

        assertEquals("Message successfully stored.", msg.sendMessage(3));
        assertEquals("Stored", msg.getDeliveryStatus());
    }

    @Test
    void testGenerateRandomMessageID() {
        String id = Message.generateRandomMessageID();
        assertEquals(10, id.length());
        assertTrue(id.matches("\\d{10}"));  // only digits
    }

    @Test
    void testAddAndReturnTotalMessages() {
        Message msgSystem = new Message();
        // Note: messageStore is static, so this may accumulate from other tests

        Message msg1 = new Message("1111111111", 0, "+27721234567", "Hello", "11:0:HELLOHELLO", "Sent");
        Message msg2 = new Message("2222222222", 1, "+27729876543", "Hi", "22:1:HIHI", "Stored");

        msgSystem.addMessageToStore(msg1);
        msgSystem.addMessageToStore(msg2);

        assertTrue(msgSystem.returnTotalMessages() >= 2);
    }

    @Test
    void testMessageGettersAndSetters() {
        Message msg = new Message();

        msg.setMessageID("1234567890");
        msg.setNumMessagesSent(5);
        msg.setRecipientNumber("+27721234567");
        msg.setMessageContent("Test content");

        assertEquals("1234567890", msg.getMessageID());
        assertEquals(5, msg.getNumMessagesSent());
        assertEquals("+27721234567", msg.getRecipientNumber());
        assertEquals("Test content", msg.getMessageContent());
    }
}