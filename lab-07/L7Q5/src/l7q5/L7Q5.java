/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l7q5;

import java.io.ObjectInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class L7Q5 {

    public static void main(String[] args) {
        
        String[] names;
        int[] ages;
        char[] genders;
        
        try{
            ObjectInputStream inputStream = new ObjectInputStream(new FileInputStream("person.dat"));
            
            int total = inputStream.readInt();
            names = new String[total];
            ages = new int[total];
            genders = new char[total];
            
            for(int i=0; i<total ; i++){
                names[i] = inputStream.readUTF();
                ages[i] = inputStream.readInt();
                genders[i] = inputStream.readChar();
                
            }
            
            inputStream.close();
            
        }catch(FileNotFoundException e){
            System.out.println("person.dat was not found.");
            return;            
        }catch(IOException e){
            System.out.println("Problem with file input.");
            return;
        }
        
        for(int pass =0;pass<names.length-1;pass++){
            for(int i=0;i<names.length-1-pass;i++){
                if(names[i].compareTo(names[i+1]) > 0){
                    String tempNames=names[i];
                    names[i]=names[i+1];
                    names[i+1]=tempNames;
                    
                    int tempAges=ages[i];
                    ages[i]=ages[i+1];
                    ages[i+1]=tempAges;
                    
                    char tempGender =genders[i];
                    genders[i]=genders[i+1];
                    genders[i+1]=tempGender;
                }
            }
        }
        
        System.out.printf("%-15s %4s  %s%n","Name","Age","Gender");
        for(int i=0;i<names.length;i++){
            String gender = genders[i]=='M'? "Male":"Female";
            System.out.printf("%-15s %4s  %s%n",names[i],ages[i],gender);
        }
    }
    
}
