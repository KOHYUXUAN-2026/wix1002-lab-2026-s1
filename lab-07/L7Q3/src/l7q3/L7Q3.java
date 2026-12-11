/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l7q3;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.PrintWriter;
import java.io.FileOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;


public class L7Q3 {

    public static String reverse(String s){
        String result="";
        for(int i=s.length()-1;i>=0;i--){
            result+=s.charAt(i);
        }
        return result;
    }
    public static void main(String[] args) {
        
        // Get the input file name from command-line arguments.
        // If no argument is provided, use course.txt as the default file.
        String input = args.length > 0 ? args[0] : "course.txt";
        
        try{
            BufferedReader inputStream = new BufferedReader(new FileReader(input));
            PrintWriter outputStream = new PrintWriter(new FileOutputStream("reverse.txt"));
            String line;
            int count =0;
            while((line=inputStream.readLine())!=null){
                outputStream.println(reverse(line));
                count++;
            }
            inputStream.close();
            outputStream.close();
            System.out.println(count+" lines of "+input+" reversed into reverse.txt");
               
        }catch(FileNotFoundException e){
            System.out.println(input+" was not found.");
        }catch(IOException e){
            System.out.println("Error reading from file.");
        }
    }
    
}
