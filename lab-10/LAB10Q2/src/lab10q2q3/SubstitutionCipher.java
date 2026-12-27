
package lab10q2q3;
import java.io.*;
import java.util.Scanner;

public class SubstitutionCipher implements MessageEncoder {
    
    private String inputFileName;
    private String outputFileName;
    private int shift;
    
    public SubstitutionCipher(String inputFileName,String outputFileName, int shift){
        this.inputFileName = inputFileName;
        this.outputFileName = outputFileName;
        this.shift = shift;
    }
    
    @Override
    public String encode(String plainText){
        return shiftText(plainText,shift);
    }
    
    @Override
    public String decode(String cipherText) {
        return shiftText(cipherText, -shift);
    }

    // Reads the plain text from the input file and writes the cipher text.
    public void encodeFile() {
        convertFile(true); //true: encode
    }

    // Reads the cipher text from the input file and writes the plain text.
    public void decodeFile() {
        convertFile(false); //false: decode
    }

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

    private static String shiftText(String text, int amount) {

        // Keep the shift value between 0 and 25
        int k = amount % 26;

        // Handle negative shift values
        if (k < 0) {
            k += 26;
        }

        // Store the converted text
        StringBuilder result = new StringBuilder(text.length());

        for (int i = 0; i < text.length(); i++) {

            char c = text.charAt(i);

            // Check if the character is an uppercase letter
            if (c >= 'A' && c <= 'Z') {
                // Shift the uppercase letter and keep it within A-Z
                c = (char) ('A' + (c - 'A' + k) % 26);

            // Check if the character is a lowercase letter
            } else if (c >= 'a' && c <= 'z') {
                // Shift the lowercase letter and keep it within a-z
                c = (char) ('a' + (c - 'a' + k) % 26);
            }

            // Add the character to the result
            result.append(c);
        }

        // Return the converted text as a String
        return result.toString();
    }
}
