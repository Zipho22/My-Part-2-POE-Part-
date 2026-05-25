/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.chatapp;


import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Message {
    
    //Declaring variables
    String messageID; //ID for each message
    int messageNumber; //Message number
    String recipient; //Recipient cell number
    String message; //The main message tex

    //Sharing all message objects
    static int totalMessages = 0;

    //Runs when a new messagw is created
    public Message(String ID, int Digits,
                   String Cell, String messages) {

        messageID = ID;
        messageNumber = Digits;
        recipient = Cell;
        message = messages;
    }


    //Condition to ensure message ID is not long and meets requirements
    public boolean checkMessageID() {
        return messageID.length() <= 10;
    }

    //Validates South African number format
    public String checkRecipientCell() {

        if (recipient.startsWith("+") && recipient.length() <= 13) {
            return "Cell phone number successfully captured.";
        } else {
            return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        }
    }
    
    //makes sure that message length is correct
    public String checkMessageLength() {

        if (message.length() <= 250) {
            return "Message ready to send.";
        } else {
            int extra = message.length() - 250;
            return "Message exceeds 250 characters by " + extra +
                   " characters; please reduce the size.";
        }
    }

    
    //Short unique identifier for the message
    public String createMessageHash() {
 
        //Split message to words
        String[] words = message.split(" ");

        //first word
        String firstWord = words[0].toUpperCase();
        String lastWord = words[words.length - 1].toUpperCase();
 
        
        return messageID.substring(0, 2) + ":" +
               messageNumber + ":" +
               firstWord + lastWord;
    }

    
    //Option for Send/Store and Discard
    
    public String sentMessage(int choice) {

        if (choice == 1) {

            totalMessages++;
            return "Message successfully sent.";

        } else if (choice == 2) {

            storeMessage();
            return "Message discarded.";

        } else if(choice == 3) {
            
            storeMessage();
            return "Message successfully stored.";
            
        } else {
            
            return"Invalid option.";
        }
    }

    
    // Print message
    public String printMessages() {

        return "\nMessage ID: " + messageID +
               "\nMessage Hash: " + createMessageHash() +
               "\nRecipient: " + recipient +
               "\nMessage: " + message;
    }

    
    // Total messages
    public int returnTotalMessages() {
        return totalMessages;
    }


    // Store in JSON file
    public String storeMessage() {

        String json =
                "{\n" +
                "  \"MessageID\": \"" + messageID + "\",\n" +
                "  \"MessageNumber\": \"" + messageNumber + "\",\n" +
                "  \"Recipient\": \"" + recipient + "\",\n" +
                "  \"Message\": \"" + message + "\"\n" +
                "}\n";

        try {

            FileWriter file = new FileWriter("messages.json", true);
            file.write(json);
            file.close();

            return "Message successfully stored.";

        } catch (IOException e) {
            return "Error storing message.";
        }
    }
}