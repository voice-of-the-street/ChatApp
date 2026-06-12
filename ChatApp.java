import java.util.Scanner;
import java.util.Random;

public class ChatApp {

    static Scanner scanner = new Scanner(System.in);

    // LOGIN DETAILS
    static String correctUsername = "Lunga";
    static String correctPassword = "0416";

    // ARRAYS (REQUIRED)
    static String[] sender;
    static String[] recipient;
    static String[] sendMessage;
    static String[] storedMessages;
    static String[] messageID;
    static String[] messageHash;
    static String[] disregardedMessages;

    static int messageCount = 0;

    public static void main(String[] args) {

        int attempts = 3;
        boolean loggedIn = false;

        System.out.println("=================================");
        System.out.println("         QUICKCHAT SYSTEM");
        System.out.println("=================================");

        // LOGIN
        while (attempts > 0) {

            System.out.print("\nEnter Username: ");
            String username = scanner.nextLine();

            System.out.print("Enter Password: ");
            String password = scanner.nextLine();

            if (username.equalsIgnoreCase(correctUsername) && password.equals(correctPassword)) {
                loggedIn = true;
                break;
            } else {
                attempts--;
                System.out.println("❌ Incorrect login. Attempts left: " + attempts);
            }
        }

        if (!loggedIn) {
            System.out.println("Too many failed attempts. Program closed.");
            return;
        }

        System.out.println("\n✅ Login Successful!");

        System.out.print("How many messages would you like to send? ");
        int size = scanner.nextInt();
        scanner.nextLine();

        // INITIALIZE ARRAYS
        sender = new String[size];
        recipient = new String[size];
        sendMessage = new String[size];
        storedMessages = new String[size];
        messageID = new String[size];
        messageHash = new String[size];
        disregardedMessages = new String[size];

        int choice;

        do {
            System.out.println("\n========== MENU ==========");
            System.out.println("1. Send Message");
            System.out.println("2. Show Recent Messages");
            System.out.println("3. Quit");
            System.out.println("4. Stored Messages");
            System.out.print("Choose option: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    sendMessage();
                    break;

                case 2:
                    showRecentMessages();
                    break;

                case 3:
                    System.out.println("👋 Exiting QuickChat...");
                    break;

                case 4:
                    storedMessageMenu();
                    break;

                default:
                    System.out.println("❌ Invalid option");
            }

        } while (choice != 3);
    }

    // ================= SEND MESSAGE =================
    public static void sendMessage() {

        if (messageCount >= sendMessage.length) {
            System.out.println("❌ Message limit reached.");
            return;
        }

        System.out.print("Enter Sender Name: ");
        String s = scanner.nextLine();

        System.out.print("Enter Recipient: ");
        String r = scanner.nextLine();

        System.out.print("Enter Message: ");
        String m = scanner.nextLine();

        String id = generateMessageID();
        String hash = createHash(id, m, messageCount);

        sender[messageCount] = s;
        recipient[messageCount] = r;
        sendMessage[messageCount] = m;
        storedMessages[messageCount] = m;
        messageID[messageCount] = id;
        messageHash[messageCount] = hash;

        messageCount++;

        System.out.println("\n✅ Message Sent!");
        System.out.println("ID: " + id);
        System.out.println("Hash: " + hash);
    }

    // ================= RECENT MESSAGES =================
    public static void showRecentMessages() {

        if (messageCount == 0) {
            System.out.println("No messages yet.");
            return;
        }

        for (int i = 0; i < messageCount; i++) {
            System.out.println("\nMessage " + (i + 1));
            System.out.println("Sender   : " + sender[i]);
            System.out.println("Recipient: " + recipient[i]);
            System.out.println("Message  : " + sendMessage[i]);
            System.out.println("ID       : " + messageID[i]);
            System.out.println("Hash     : " + messageHash[i]);
        }
    }

    // ================= STORED MESSAGE MENU =================
    public static void storedMessageMenu() {

        int opt;

        do {
            System.out.println("\n===== STORED MESSAGES MENU =====");
            System.out.println("1. Display All Stored Messages");
            System.out.println("2. Show Longest Message");
            System.out.println("3. Search by Message ID");
            System.out.println("4. Filter by Recipient");
            System.out.println("5. Delete Message by ID");
            System.out.println("6. Full Report");
            System.out.println("7. Back");
            System.out.print("Choose: ");

            opt = scanner.nextInt();
            scanner.nextLine();

            switch (opt) {

                case 1:
                    displayStored();
                    break;

                case 2:
                    longestMessage();
                    break;

                case 3:
                    searchByID();
                    break;

                case 4:
                    filterByRecipient();
                    break;

                case 5:
                    deleteByID();
                    break;

                case 6:
                    fullReport();
                    break;
            }

        } while (opt != 7);
    }

    // ================= FEATURES =================

    public static void displayStored() {
        for (int i = 0; i < messageCount; i++) {
            System.out.println(sender[i] + " -> " + recipient[i] + ": " + storedMessages[i]);
        }
    }

    public static void longestMessage() {
        int maxIndex = 0;

        for (int i = 1; i < messageCount; i++) {
            if (storedMessages[i].length() > storedMessages[maxIndex].length()) {
                maxIndex = i;
            }
        }

        System.out.println("Longest Message: " + storedMessages[maxIndex]);
    }

    public static void searchByID() {
        System.out.print("Enter Message ID: ");
        String id = scanner.nextLine();

        for (int i = 0; i < messageCount; i++) {
            if (messageID[i].equals(id)) {
                System.out.println("Recipient: " + recipient[i]);
                System.out.println("Message  : " + storedMessages[i]);
                return;
            }
        }

        System.out.println("Message not found.");
    }

    public static void filterByRecipient() {
        System.out.print("Enter Recipient: ");
        String r = scanner.nextLine();

        for (int i = 0; i < messageCount; i++) {
            if (recipient[i].equalsIgnoreCase(r)) {
                System.out.println(sender[i] + ": " + storedMessages[i]);
            }
        }
    }

    public static void deleteByID() {
        System.out.print("Enter Message ID to delete: ");
        String id = scanner.nextLine();

        for (int i = 0; i < messageCount; i++) {

            if (messageID[i].equals(id)) {

                for (int j = i; j < messageCount - 1; j++) {
                    sender[j] = sender[j + 1];
                    recipient[j] = recipient[j + 1];
                    sendMessage[j] = sendMessage[j + 1];
                    storedMessages[j] = storedMessages[j + 1];
                    messageID[j] = messageID[j + 1];
                    messageHash[j] = messageHash[j + 1];
                }

                messageCount--;
                System.out.println("Message deleted.");
                return;
            }
        }

        System.out.println("ID not found.");
    }

    public static void fullReport() {
        for (int i = 0; i < messageCount; i++) {
            System.out.println("\n--- MESSAGE REPORT ---");
            System.out.println("Sender   : " + sender[i]);
            System.out.println("Recipient: " + recipient[i]);
            System.out.println("Message  : " + storedMessages[i]);
            System.out.println("ID       : " + messageID[i]);
            System.out.println("Hash     : " + messageHash[i]);
        }
    }

    // ================= HELPERS =================
    public static String generateMessageID() {
        Random rand = new Random();
        return "MSG" + (100000 + rand.nextInt(900000));
    }

    public static String createHash(String id, String msg, int num) {
        String first = msg.split(" ")[0];
        String last = msg.split(" ")[msg.split(" ").length - 1];

        return (id.substring(0, 3) + num + first + last).toUpperCase();
    }
}