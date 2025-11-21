/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.poe_part2;

import javax.swing.JOptionPane;
import javax.swing.UIManager;
import java.awt.*;
import java.util.*;
import java.io.*;
import javax.swing.Box;
import javax.swing.BoxLayout;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;

/**
 *
 * @author RC_Student_Lab
 */
public class POE_Part2 {
    private static boolean exit;
    private static int Total_messages = 0;
    private static int Message_count;
    private static int messageCounter = 0;
    static final JSONArray messageStorage = new JSONArray();
    private static ArrayList<JSONObject> sentMessages = new ArrayList<JSONObject>();
    private static int maxMessages;


    public static void main(String[] args) {
        // Set lavender background color for all dialogs
        setLavenderBackground();
        
        // Login loop
        boolean loggedIn = false;
        while (!loggedIn) {
            loggedIn = login("", "");
        }
        
        while (!exit) {
            String[] Options = {
                "1. Send Message", 
                "2. Show Recently Sent",
                "3. Display the sender and recipient of all the sent messages",
                "4. Display the longest sent message",
                "5. Search Message ID",
                "6. Search for all messages sent to a particular recipient",
                "7. Delete a messsage using Hash",
                "8. Display report that lists full details of all messsages",
                "9. Quit",
            };
            
            // Create vertical option dialog
            int Choice = showVerticalOptionDialog("Choose an option:", "Welcome to QuickChat", Options);
                    
            switch (Choice) {
                case 0: sendMessage();
                break;
                case 1: showRecentlySentMessages();
                break;
                case 2: displaySenderAndRecipients();
                break;
                case 3: DisplayLongestMessage();
                break;
                case 4: search_MessagesID();
                break;
                case 5: Search_Recipient();
                break;
                case 6: DeleteUsingHash();
                break;
                case 7: ReportwithFullDetails();
                break; 
                case 8: //Quit
                    exit = true;
                    break;
                default: showMessageDialog("Invalid option selected. Please try again.");
                break;
            }
        }
    }
    
    // Method to set lavender background color
    private static void setLavenderBackground() {
        Color lavender = new Color(230, 230, 250);
        UIManager.put("OptionPane.background", lavender);
        UIManager.put("Panel.background", lavender);
        UIManager.put("OptionPane.messageForeground", Color.BLACK);
    }
    
    // Method to create vertical option dialog
    private static int showVerticalOptionDialog(String message, String title, String[] options) {
        // Create a custom panel with vertical box layout
        javax.swing.JPanel panel = new javax.swing.JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(230, 230, 250));
        
        // Add message label
        javax.swing.JLabel messageLabel = new javax.swing.JLabel(message);
        messageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(messageLabel);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        
        // Add options as labels with numbers
        for (int i = 0; i < options.length; i++) {
            javax.swing.JLabel optionLabel = new javax.swing.JLabel(options[i]);
            optionLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            panel.add(optionLabel);
            panel.add(Box.createRigidArea(new Dimension(0, 5)));
        }
        
        // Add input field for choice
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        javax.swing.JLabel inputLabel = new javax.swing.JLabel("Enter your choice (1-9):");
        inputLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(inputLabel);
        javax.swing.JTextField choiceField = new javax.swing.JTextField(10);
        choiceField.setAlignmentX(Component.CENTER_ALIGNMENT);
        choiceField.setMaximumSize(new Dimension(100, 25));
        panel.add(choiceField);
        
        int result = JOptionPane.showConfirmDialog(null, panel, title, 
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        
        if (result == JOptionPane.OK_OPTION) {
            try {
                int choice = Integer.parseInt(choiceField.getText()) - 1;
                if (choice >= 0 && choice < options.length) {
                    return choice;
                }
            } catch (NumberFormatException e) {
                // Will return -1 and show default message
            }
        }
        return -1;
    }
    
    // Custom message dialog with lavender background
    private static void showMessageDialog(String message) {
        javax.swing.JPanel panel = new javax.swing.JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(230, 230, 250));
        javax.swing.JLabel messageLabel = new javax.swing.JLabel(message);
        messageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(messageLabel);
        JOptionPane.showMessageDialog(null, panel, "Message", JOptionPane.INFORMATION_MESSAGE);
    }
    
    static boolean login(String administrator, String password){
        // Create custom login panel with lavender background
        javax.swing.JPanel loginPanel = new javax.swing.JPanel();
        loginPanel.setLayout(new BoxLayout(loginPanel, BoxLayout.Y_AXIS));
        loginPanel.setBackground(new Color(230, 230, 250));
        
        javax.swing.JLabel userLabel = new javax.swing.JLabel("Enter your administrator username:");
        userLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        javax.swing.JTextField userField = new javax.swing.JTextField(20);
        userField.setAlignmentX(Component.CENTER_ALIGNMENT);
        userField.setMaximumSize(new Dimension(200, 25));
        
        javax.swing.JLabel passLabel = new javax.swing.JLabel("Enter password:");
        passLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        javax.swing.JPasswordField passField = new javax.swing.JPasswordField(20);
        passField.setAlignmentX(Component.CENTER_ALIGNMENT);
        passField.setMaximumSize(new Dimension(200, 25));
        
        loginPanel.add(userLabel);
        loginPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        loginPanel.add(userField);
        loginPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        loginPanel.add(passLabel);
        loginPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        loginPanel.add(passField);
        
        int result = JOptionPane.showConfirmDialog(null, loginPanel, "Login", 
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        
        if (result == JOptionPane.OK_OPTION) {
            String User_name = userField.getText();
            String pass_word = new String(passField.getPassword());
            
            if ("administrator".equals(User_name) && "5678".equals(pass_word)){
                showMessageDialog("Login successful!");
                return true;
            } else {
                showMessageDialog("Login failed! Please check your credentials and try again.");
                return false;
            }
        }
        return false;
    }
    
    static void sendMessage() {
        long messageId = 10000000000L + new Random().nextInt(900000000);
        messageCounter++;
        
        // Create custom panel for recipient input
        javax.swing.JPanel recipientPanel = new javax.swing.JPanel();
        recipientPanel.setLayout(new BoxLayout(recipientPanel, BoxLayout.Y_AXIS));
        recipientPanel.setBackground(new Color(230, 230, 250));
        
        javax.swing.JLabel recipientLabel = new javax.swing.JLabel("Enter recipient number (+CCXXXXXXXXXX):");
        recipientLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        javax.swing.JTextField recipientField = new javax.swing.JTextField(20);
        recipientField.setAlignmentX(Component.CENTER_ALIGNMENT);
        recipientField.setMaximumSize(new Dimension(200, 25));
        
        recipientPanel.add(recipientLabel);
        recipientPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        recipientPanel.add(recipientField);
        
        int recipientResult = JOptionPane.showConfirmDialog(null, recipientPanel, 
                "Recipient", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        
        if (recipientResult != JOptionPane.OK_OPTION) return;
        
        String recipient = recipientField.getText();
        if (recipient == null || !recipient.matches("^\\+\\d{9,12}$")) {
            recipient = CheckRecipient(recipient);
        }
        if (recipient == null) return;
        
        // Create custom panel for message input
        javax.swing.JPanel messagePanel = new javax.swing.JPanel();
        messagePanel.setLayout(new BoxLayout(messagePanel, BoxLayout.Y_AXIS));
        messagePanel.setBackground(new Color(230, 230, 250));
        
        javax.swing.JLabel messageLabel = new javax.swing.JLabel("Enter your message (max 250 chars):");
        messageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        javax.swing.JTextArea messageArea = new javax.swing.JTextArea(5, 20);
        messageArea.setLineWrap(true);
        messageArea.setWrapStyleWord(true);
        javax.swing.JScrollPane scrollPane = new javax.swing.JScrollPane(messageArea);
        scrollPane.setAlignmentX(Component.CENTER_ALIGNMENT);
        scrollPane.setMaximumSize(new Dimension(300, 150));
        
        messagePanel.add(messageLabel);
        messagePanel.add(Box.createRigidArea(new Dimension(0, 10)));
        messagePanel.add(scrollPane);
        
        int messageResult = JOptionPane.showConfirmDialog(null, messagePanel, 
                "Message", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        
        if (messageResult != JOptionPane.OK_OPTION) return;
        
        String message = messageArea.getText();
        if (message == null || message.length() > 250) {
            showMessageDialog("Please enter a message of less than 250 characters.");
            return;
        }
        
        String [] words = message.trim().split("\\s+");
        String hash = String.format("%02d:%d:%s%s",
                Long.valueOf(Long.toString(messageId).substring(0, 2)),
                messageCounter, 
                words[0].toUpperCase(),
                words.length > 1 ? words[words.length - 1].toUpperCase(): "");
        
        String[] actions = {"Send","Disregard", "Store"};
        int action = showVerticalOptionDialog("Choose what to do with this message:", "Message Options", actions);
        
        if (action == 1) {
            showMessageDialog("Message disregarded.");
            return;
        }
        
        JSONObject jsonMessage = new JSONObject();
        jsonMessage.put("MessageID", messageId);
        jsonMessage.put("MessageHash", hash);
        jsonMessage.put("Recipient", recipient);
        jsonMessage.put("Message", message);
        jsonMessage.put("Sender", "administrator");
        
        if (action == 2) {
            messageStorage.add(jsonMessage);
            showMessageDialog("Message stored.");
            return;
        }
        
        sentMessages.add(jsonMessage);
        Total_messages++;
        
        // Create custom success panel
        javax.swing.JPanel successPanel = new javax.swing.JPanel();
        successPanel.setLayout(new BoxLayout(successPanel, BoxLayout.Y_AXIS));
        successPanel.setBackground(new Color(230, 230, 250));
        
        javax.swing.JLabel successLabel = new javax.swing.JLabel("Message Sent!");
        successLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        javax.swing.JLabel idLabel = new javax.swing.JLabel("Message ID: " + messageId);
        idLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        javax.swing.JLabel hashLabel = new javax.swing.JLabel("Message Hash: " + hash);
        hashLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        javax.swing.JLabel msgLabel = new javax.swing.JLabel("Message: " + message);
        msgLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        successPanel.add(successLabel);
        successPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        successPanel.add(idLabel);
        successPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        successPanel.add(hashLabel);
        successPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        successPanel.add(msgLabel);
        
        JOptionPane.showMessageDialog(null, successPanel, "Success", JOptionPane.INFORMATION_MESSAGE);
    }
    
    static void saveMessagesToJSON(){
        try (FileWriter file = new FileWriter("storedMessage.json")) {
            file.write(messageStorage.toJSONString());
            file.flush();
            System.out.println("Stored messages saved to storedMessages.json");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    private static String CheckRecipient (String recipient){
        if (recipient == null || !recipient.matches("\\+\\d{9,12}")) {
            showMessageDialog("Invalid number. Must include international code and be <= 12 digits.");
            return null;
        }
        return recipient;
    }
    
    static void showRecentlySentMessages() {
        if (messageStorage.isEmpty()){
            showMessageDialog("No stored messages found.");
            return;
        }
        
        // Create custom panel for displaying messages
        javax.swing.JPanel messagePanel = new javax.swing.JPanel();
        messagePanel.setLayout(new BoxLayout(messagePanel, BoxLayout.Y_AXIS));
        messagePanel.setBackground(new Color(230, 230, 250));
        
        javax.swing.JLabel titleLabel = new javax.swing.JLabel("Stored Messages:");
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        messagePanel.add(titleLabel);
        messagePanel.add(Box.createRigidArea(new Dimension(0, 10)));
        
        for (Object obj : messageStorage){
            JSONObject msg = (JSONObject) obj;
            javax.swing.JLabel idLabel = new javax.swing.JLabel("ID: " + msg.get("MessageID"));
            idLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            javax.swing.JLabel recipientLabel = new javax.swing.JLabel("Recipient: " + msg.get("Recipient"));
            recipientLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            javax.swing.JLabel separator = new javax.swing.JLabel("---");
            separator.setAlignmentX(Component.CENTER_ALIGNMENT);
            
            messagePanel.add(idLabel);
            messagePanel.add(recipientLabel);
            messagePanel.add(separator);
            messagePanel.add(Box.createRigidArea(new Dimension(0, 10)));
        }
        
        // Put the panel in a scroll pane in case there are many messages
        javax.swing.JScrollPane scrollPane = new javax.swing.JScrollPane(messagePanel);
        scrollPane.setPreferredSize(new Dimension(400, 300));
        
        JOptionPane.showMessageDialog(null, scrollPane, "Recently Sent Messages", JOptionPane.INFORMATION_MESSAGE);
    }
    
    static String createHash(int messageId, int counter, String msg){
        String[] words = msg.trim().split("\\s+");
        String first = words.length > 0 ? words[0].toUpperCase() : "";
        String last = words.length > 1 ? words[words.length - 1].toUpperCase() : "";
        return String.format("%02d:%d:%s%s", messageId % 100, counter, first, last);
    }

    static void displaySenderAndRecipients(){
        if (sentMessages.isEmpty()) {
            showMessageDialog("No sent messages found.");
            return;
        }
        
        // Create vertical panel for display
        javax.swing.JPanel panel = new javax.swing.JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(230, 230, 250));
        
        javax.swing.JLabel titleLabel = new javax.swing.JLabel("Sender and Recipients:");
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(titleLabel);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        
        for (JSONObject msg : sentMessages) {
            javax.swing.JLabel infoLabel = new javax.swing.JLabel("Sender: " + msg.get("Sender") + 
                    ", Recipient: " + msg.get("Recipient"));
            infoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            panel.add(infoLabel);
            panel.add(Box.createRigidArea(new Dimension(0, 5)));
        }
        
        JOptionPane.showMessageDialog(null, panel, "Senders and Recipients", JOptionPane.INFORMATION_MESSAGE);
    }

    // Method that is used to display the longest sent message.
    static void DisplayLongestMessage(){
        JSONObject longest = null;
        for (JSONObject msg : sentMessages){
           if (longest == null || msg.get("Message").toString().length() > longest.get("Message").toString().length()){
              longest = msg;
           }
        }

        if (longest != null){
            // Create vertical panel for display
            javax.swing.JPanel panel = new javax.swing.JPanel();
            panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
            panel.setBackground(new Color(230, 230, 250));
            
            javax.swing.JLabel titleLabel = new javax.swing.JLabel("Longest Message:");
            titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            javax.swing.JLabel senderLabel = new javax.swing.JLabel("Sender: " + longest.get("Sender"));
            senderLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            javax.swing.JLabel recipientLabel = new javax.swing.JLabel("Recipient: " + longest.get("Recipient"));
            recipientLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            javax.swing.JLabel messageLabel = new javax.swing.JLabel("Message: " + longest.get("Message"));
            messageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            
            panel.add(titleLabel);
            panel.add(Box.createRigidArea(new Dimension(0, 10)));
            panel.add(senderLabel);
            panel.add(Box.createRigidArea(new Dimension(0, 5)));
            panel.add(recipientLabel);
            panel.add(Box.createRigidArea(new Dimension(0, 5)));
            panel.add(messageLabel);
            
            JOptionPane.showMessageDialog(null, panel, "Longest Message", JOptionPane.INFORMATION_MESSAGE);
        } else {
            showMessageDialog("No messages found.");
        }
    }
    
    // Method for searching recipient.
    static void Search_Recipient(){
        // Create custom panel for search input
        javax.swing.JPanel searchPanel = new javax.swing.JPanel();
        searchPanel.setLayout(new BoxLayout(searchPanel, BoxLayout.Y_AXIS));
        searchPanel.setBackground(new Color(230, 230, 250));
        
        javax.swing.JLabel searchLabel = new javax.swing.JLabel("Enter recipient number to search:");
        searchLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        javax.swing.JTextField searchField = new javax.swing.JTextField(20);
        searchField.setAlignmentX(Component.CENTER_ALIGNMENT);
        searchField.setMaximumSize(new Dimension(200, 25));
        
        searchPanel.add(searchLabel);
        searchPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        searchPanel.add(searchField);
        
        int result = JOptionPane.showConfirmDialog(null, searchPanel, 
                "Search Recipient", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        
        if (result != JOptionPane.OK_OPTION) return;
        
        String input = searchField.getText();
        
        // Create results panel
        javax.swing.JPanel resultsPanel = new javax.swing.JPanel();
        resultsPanel.setLayout(new BoxLayout(resultsPanel, BoxLayout.Y_AXIS));
        resultsPanel.setBackground(new Color(230, 230, 250));
        
        javax.swing.JLabel titleLabel = new javax.swing.JLabel("Messages for " + input + ":");
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        resultsPanel.add(titleLabel);
        resultsPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        
        boolean found = false;
        for (JSONObject msg : sentMessages) {
            if (msg.get("Recipient").toString().equals(input)){
                found = true;
                javax.swing.JLabel msgLabel = new javax.swing.JLabel("ID: " + msg.get("MessageID") + 
                        ", Message: " + msg.get("Message"));
                msgLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
                resultsPanel.add(msgLabel);
                resultsPanel.add(Box.createRigidArea(new Dimension(0, 5)));
            }
        }
        
        if (found) {
            javax.swing.JScrollPane scrollPane = new javax.swing.JScrollPane(resultsPanel);
            scrollPane.setPreferredSize(new Dimension(400, 300));
            JOptionPane.showMessageDialog(null, scrollPane, "Search Results", JOptionPane.INFORMATION_MESSAGE);
        } else {
            showMessageDialog("No Messages found for recipient.");
        }
    } 
    
    // Method used to delete the message hash.
    static void DeleteUsingHash(){
        // Create custom panel for delete input
        javax.swing.JPanel deletePanel = new javax.swing.JPanel();
        deletePanel.setLayout(new BoxLayout(deletePanel, BoxLayout.Y_AXIS));
        deletePanel.setBackground(new Color(230, 230, 250));
        
        javax.swing.JLabel deleteLabel = new javax.swing.JLabel("Enter message hash to delete:");
        deleteLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        javax.swing.JTextField hashField = new javax.swing.JTextField(20);
        hashField.setAlignmentX(Component.CENTER_ALIGNMENT);
        hashField.setMaximumSize(new Dimension(200, 25));
        
        deletePanel.add(deleteLabel);
        deletePanel.add(Box.createRigidArea(new Dimension(0, 10)));
        deletePanel.add(hashField);
        
        int result = JOptionPane.showConfirmDialog(null, deletePanel, 
                "Delete Message", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        
        if (result != JOptionPane.OK_OPTION) return;
        
        String input = hashField.getText();
        Iterator<JSONObject> iterator = sentMessages.iterator();
        while (iterator.hasNext()){
            JSONObject msg = iterator.next();
            if (msg.get("MessageHash").equals(input)) {
                iterator.remove();
                Total_messages--;
                showMessageDialog("Message deleted.");
                return;
            }
        }
        showMessageDialog("Message hash not found.");
    }
    
    // Method for displaying a report with full details.
    static void ReportwithFullDetails() {
        if (sentMessages.isEmpty()) {
            showMessageDialog("No sent messages found.");
            return;
        }
        
        // Create vertical panel for report
        javax.swing.JPanel reportPanel = new javax.swing.JPanel();
        reportPanel.setLayout(new BoxLayout(reportPanel, BoxLayout.Y_AXIS));
        reportPanel.setBackground(new Color(230, 230, 250));
        
        javax.swing.JLabel titleLabel = new javax.swing.JLabel("Full message Report:");
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        reportPanel.add(titleLabel);
        reportPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        
        for (JSONObject msg : sentMessages) {
            javax.swing.JLabel idLabel = new javax.swing.JLabel("ID: " + msg.get("MessageID"));
            idLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            javax.swing.JLabel hashLabel = new javax.swing.JLabel("Hash: " + msg.get("MessageHash"));
            hashLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            javax.swing.JLabel senderLabel = new javax.swing.JLabel("Sender: " + msg.get("Sender"));
            senderLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            javax.swing.JLabel recipientLabel = new javax.swing.JLabel("Recipient: " + msg.get("Recipient"));
            recipientLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            javax.swing.JLabel messageLabel = new javax.swing.JLabel("Message: " + msg.get("Message"));
            messageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            javax.swing.JLabel separator = new javax.swing.JLabel("----------------------");
            separator.setAlignmentX(Component.CENTER_ALIGNMENT);
            
            reportPanel.add(idLabel);
            reportPanel.add(hashLabel);
            reportPanel.add(senderLabel);
            reportPanel.add(recipientLabel);
            reportPanel.add(messageLabel);
            reportPanel.add(separator);
            reportPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        }
        
        javax.swing.JScrollPane scrollPane = new javax.swing.JScrollPane(reportPanel);
        scrollPane.setPreferredSize(new Dimension(500, 400));
        JOptionPane.showMessageDialog(null, scrollPane, "Full Message Report", JOptionPane.INFORMATION_MESSAGE);
    }
    
    // Method for searching message ID.
    static void search_MessagesID() {
        // Create custom panel for search input
        javax.swing.JPanel searchPanel = new javax.swing.JPanel();
        searchPanel.setLayout(new BoxLayout(searchPanel, BoxLayout.Y_AXIS));
        searchPanel.setBackground(new Color(230, 230, 250));
        
        javax.swing.JLabel searchLabel = new javax.swing.JLabel("Enter Message ID to search:");
        searchLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        javax.swing.JTextField idField = new javax.swing.JTextField(20);
        idField.setAlignmentX(Component.CENTER_ALIGNMENT);
        idField.setMaximumSize(new Dimension(200, 25));
        
        searchPanel.add(searchLabel);
        searchPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        searchPanel.add(idField);
        
        int result = JOptionPane.showConfirmDialog(null, searchPanel, 
                "Search Message ID", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        
        if (result != JOptionPane.OK_OPTION) return;
        
        String input = idField.getText();
        for (JSONObject msg : sentMessages) {
            if (msg.get("MessageID").toString().equals(input)) {
                // Create results panel
                javax.swing.JPanel resultsPanel = new javax.swing.JPanel();
                resultsPanel.setLayout(new BoxLayout(resultsPanel, BoxLayout.Y_AXIS));
                resultsPanel.setBackground(new Color(230, 230, 250));
                
                javax.swing.JLabel foundLabel = new javax.swing.JLabel("Found Message:");
                foundLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
                javax.swing.JLabel recipientLabel = new javax.swing.JLabel("Recipient: " + msg.get("Recipient"));
                recipientLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
                javax.swing.JLabel messageLabel = new javax.swing.JLabel("Message: " + msg.get("Message"));
                messageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
                
                resultsPanel.add(foundLabel);
                resultsPanel.add(Box.createRigidArea(new Dimension(0, 10)));
                resultsPanel.add(recipientLabel);
                resultsPanel.add(Box.createRigidArea(new Dimension(0, 5)));
                resultsPanel.add(messageLabel);
                
                JOptionPane.showMessageDialog(null, resultsPanel, "Search Results", JOptionPane.INFORMATION_MESSAGE);
                return; 
            }
        }
        showMessageDialog("Message ID not found.");
    }
}
                
