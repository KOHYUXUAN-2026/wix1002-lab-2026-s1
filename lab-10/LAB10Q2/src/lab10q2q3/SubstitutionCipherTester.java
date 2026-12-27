package lab10q2q3;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class SubstitutionCipherTester {

    public static void main(String[] args) {

        // Test encoding and decoding using files
        SubstitutionCipher encoder = new SubstitutionCipher("message.txt", "cipher.txt", 3);
        encoder.encodeFile();

        SubstitutionCipher decoder = new SubstitutionCipher("cipher.txt", "decoded.txt", 3);
        decoder.decodeFile();

        // Display the contents of each file
        show("message.txt");
        show("cipher.txt");
        show("decoded.txt");

        // Test encoding using the MessageEncoder interface
        MessageEncoder m = new SubstitutionCipher("", "", 3);
        System.out.println("encode(\"Hello, World! xyz\") = " + m.encode("Hello, World! xyz"));

        // Test a negative shift
        MessageEncoder back = new SubstitutionCipher("", "", -1);
        System.out.println("shift -1: encode(\"abc ABC\") = " + back.encode("abc ABC"));

        // Test a shift value greater than 26
        MessageEncoder big = new SubstitutionCipher("", "", 29);
        System.out.println("shift 29: encode(\"abc\") = " + big.encode("abc") + " (29 wraps to 3)");

        // Check if decoding can restore the original text
        System.out.println("decode(encode(text)) == text: "
                + m.decode(m.encode("Java 27, WIX1002!")).equals("Java 27, WIX1002!"));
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