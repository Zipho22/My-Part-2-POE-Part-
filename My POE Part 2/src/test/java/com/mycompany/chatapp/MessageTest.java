/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.chatapp;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MessageTest {

   
    // Testing message length
   
    @Test
    public void testMessageLengthSuccess() {

        Message msg = new Message(
                "0012345678",
                0,
                "+27718693002",
                "Hi Mike, can you join us for dinner tonight?"
        );

        assertEquals(
                "Message ready to send.",
                msg.checkMessageLength()
        );
    }

    // Testing message length(FAILURE)
   
    @Test
    public void testMessageLengthFailure() {

        String longMessage = new String(new char[260]).replace("\0", "a");

        Message msg = new Message(
                "0012345678",
                0,
                "+27718693002",
                longMessage
        );

        assertTrue(
                msg.checkMessageLength().startsWith("Message exceeds 250 characters by")
        );
    }

    
    //Testing recipient (SUCCESS)
   
    @Test
    public void testRecipientSuccess() {

        Message msg = new Message(
                "0012345678",
                0,
                "+27718693002",
                "Hi Mike"
        );

        assertEquals(
                "Cell phone number successfully captured.",
                msg.checkRecipientCell()
        );
    }

    //Testing recipient (FAILURE)
    @Test
    public void testRecipientFailure() {

        Message msg = new Message(
                "0012345678",
                0,
                "08575975889",
                "Hi Keegan, did you receive the payment?"
        );

        assertEquals(
                "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.",
                msg.checkRecipientCell()
        );
    }

    // Message hash testing(CASE 1)

    @Test
    public void testMessageHashCase1() {

        Message msg = new Message(
                "0012345678",
                0,
                "+27718693002",
                "Hi Mike can you join us for dinner tonight"
        );

        assertEquals(
                "00:0:HITONIGHT",
                msg.createMessageHash()
        );
    }

    
    //Testing message ID
   
    @Test
    public void testMessageID() {

        Message msg = new Message(
                "0012345678",
                0,
                "+27718693002",
                "Test Message"
        );

        assertTrue(msg.checkMessageID());
    }

    // Message Send Options tests
    @Test
    public void testMessageSentSend() {

        Message msg = new Message(
                "0012345678",
                0,
                "+27718693002",
                "Test Message"
        );

        assertEquals(
                "Message successfully sent.",
                msg.sentMessage(1)
        );
    }

    @Test
    public void testMessageSentDiscard() {

        Message msg = new Message(
                "0012345678",
                0,
                "+27718693002",
                "Test Message"
        );

        assertEquals(
                "Message discarded.",
                msg.sentMessage(2)
        );
    }

    @Test
    public void testMessageSentStore() {

        Message msg = new Message(
                "0012345678",
                0,
                "+27718693002",
                "Test Message"
        );

        assertEquals(
                "Message successfully stored.",
                msg.sentMessage(3)
        );
    }

    // Total Messages Tests
    @Test
    public void testTotalMessages() {

        Message.totalMessages = 5;

        Message msg = new Message(
                "0012345678",
                0,
                "+27718693002",
                "Test Message"
        );

        assertEquals(
                5,
                msg.returnTotalMessages()
        );
    }
}