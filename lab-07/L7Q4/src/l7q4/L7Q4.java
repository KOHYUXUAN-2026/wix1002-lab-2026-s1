/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l7q4;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.FileNotFoundException;
import java.io.FileReader;

public class L7Q4 {

    public static void main(String[] args) {
       
        String inputName = args.length>0? args[0] : "lecturer.txt"; 
        int characters =0;
        int words =0;
        int lines=0;
        
        try{
            BufferedReader inputStream = new BufferedReader(new FileReader(inputName));
            String line;
            while((line=inputStream.readLine())!=null){
                lines++;
                characters += line.length(); //count characters, line break are not count
                
                //check whether the line is not empty
                if(!line.trim().isEmpty()){
                    
                    //split the line by one or more whitespace 
                    //the result will be a string array ,so use .length to count the word
                    words += line.trim().split("\\s+").length;
                }
                
            }
            inputStream.close();
            
        }catch(FileNotFoundException e){
            System.out.println(inputName+" was not found.");
            return;
        }catch(IOException e){
            System.out.println("Error reading from file.");
            return;
        }
        System.out.println("File: "+inputName);
        System.out.println("Characters: "+characters);
        System.out.println("Words: "+words);
        System.out.println("Lines: "+lines);
    }
    
}
