package lab10q2q3;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ShuffleCipherTester {

    public static void main(String[] args) {

        // Test the example given in the question
        System.out.println("shuffle(\"abcde\") = " + ShuffleCipher.shuffle("abcde"));

        // Test encoding the message three times
        String s = "programming";
        System.out.println("Encode \"" + s + "\" with N = 3:");

        for (int i = 1; i <= 3; i++) {
            s = ShuffleCipher.shuffle(s);
            System.out.println("  shuffle " + i + ": " + s);
        }

        // Test decoding to restore the original message
        System.out.println("Decode:");

        for (int i = 1; i <= 3; i++) {
            s = ShuffleCipher.unshuffle(s);
            System.out.println("  unshuffle " + i + ": " + s);
        }

        // Test encoding and decoding using files
        new ShuffleCipher("message.txt", "shuffled.txt", 2).encodeFile();
        new ShuffleCipher("shuffled.txt", "unshuffled.txt", 2).decodeFile();

        // Display the contents of both files
        show("shuffled.txt");
        show("unshuffled.txt");

        // Test different message lengths and shuffle values
        int checked = 0, failed = 0;

        for (int len = 0; len <= 60; len++) {
            StringBuilder text = new StringBuilder();

            // Create a test message with different characters
            for (int i = 0; i < len; i++) {
                text.append((char) ('!' + i));
            }

            for (int n = 0; n <= 12; n++) {

                // Use the MessageEncoder interface to create a ShuffleCipher object
                MessageEncoder m = new ShuffleCipher("", "", n);
                checked++;

                // Check whether decoding restores the original message
                if (!m.decode(m.encode(text.toString())).equals(text.toString())) {
                    failed++;
                }
            }
        }

        System.out.println("Round trips checked: " + checked + ", failed: " + failed);

        // Test both cipher classes using the same interface type
        MessageEncoder[] encoders = {
            new SubstitutionCipher("", "", 3),
            new ShuffleCipher("", "", 1)
        };

        for (MessageEncoder m : encoders) {
            String c = m.encode("Polymorphism");
            System.out.println(m.getClass().getSimpleName() + ": " + c + " -> " + m.decode(c));
        }
    }

    // Read and display the contents of a file
    private static void show(String fileName) {
        System.out.println("--- " + fileName + " ---");

        try (Scanner in = new Scanner(new File(fileName))) {

            // Read the file line by line
            while (in.hasNextLine()) {
                System.out.println(in.nextLine());
            }

        } catch (FileNotFoundException e) {
            System.out.println(fileName + " was not found");
        }
    }
}

