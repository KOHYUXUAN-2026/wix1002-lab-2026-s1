package lab10q2q3;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.util.Scanner;

public class ShuffleCipher implements MessageEncoder {

    private String inputFileName;
    private String outputFileName;
    private int n;

    // Initialize the file names and number of shuffles
    public ShuffleCipher(String inputFileName, String outputFileName, int n) {
        if (n < 0) {
            throw new IllegalArgumentException("N cannot be negative");
        }
        this.inputFileName = inputFileName;
        this.outputFileName = outputFileName;
        this.n = n;
    }

    // Shuffle the message once by combining characters from both halves
    public static String shuffle(String s) {
        int half = s.length() / 2;

        // Store the shuffled characters
        StringBuilder result = new StringBuilder(s.length());

        // Take one character from each half alternately
        for (int i = 0; i < half; i++) {
            result.append(s.charAt(i));
            result.append(s.charAt(half + i));
        }

        // Add the remaining character if the length is odd
        result.append(s.substring(2 * half));

        return result.toString();
    }

    // Reverse one shuffle to restore the original message
    public static String unshuffle(String s) {
        int half = s.length() / 2;

        // Store the characters from the two halves separately
        StringBuilder first = new StringBuilder(half);
        StringBuilder second = new StringBuilder(s.length() - half);

        // Separate the characters based on their positions
        for (int i = 0; i < half; i++) {
            first.append(s.charAt(2 * i));
            second.append(s.charAt(2 * i + 1));
        }

        // Add the remaining character to the second half
        second.append(s.substring(2 * half));

        // Join both halves to restore the original message
        return first.append(second).toString();
    }

    @Override
    public String encode(String plainText) {
        String s = plainText;

        // Shuffle the message N times
        for (int i = 0; i < n; i++) {
            s = shuffle(s);
        }

        return s;
    }

    @Override
    public String decode(String cipherText) {
        String s = cipherText;

        // Reverse the shuffle N times
        for (int i = 0; i < n; i++) {
            s = unshuffle(s);
        }

        return s;
    }

    // Read the input file and write the converted text to the output file
    public void encodeFile() {
        convertFile(true);
    }

    public void decodeFile() {
        convertFile(false);
    }

    // Convert each line depending on whether encoding or decoding
    private void convertFile(boolean encoding) {
        try (Scanner in = new Scanner(new File(inputFileName));
             PrintWriter out = new PrintWriter(new FileOutputStream(outputFileName))) {

            while (in.hasNextLine()) {
                String line = in.nextLine();
                out.println(encoding ? encode(line) : decode(line));
            }

        } catch (FileNotFoundException e) {
            System.out.println("Cannot open " + e.getMessage());
        }
    }
}
