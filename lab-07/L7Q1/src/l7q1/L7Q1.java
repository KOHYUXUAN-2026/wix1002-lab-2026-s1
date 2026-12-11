/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l7q1;
import java.util.Scanner;
import java.io.*;

public class L7Q1 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        
        String[] code ={"WXES1116","WXES1115","WXES1110","WXES1112"};
        String[] name ={"Programming I","Data Structure","Operating System","Computing Mathematics I"};
        try{
            ObjectOutputStream outputStream = new ObjectOutputStream(new FileOutputStream("coursename.dat"));
            
            for(int i=0;i<code.length;i++){
                outputStream.writeUTF(code[i]);
                outputStream.writeUTF(name[i]);
            }
            
            outputStream.close();
         
        }catch(IOException e){
            System.out.println("Problem with file output.");
            return;
        }
        
        System.out.print("Enter a course code: ");
        String search = sc.nextLine().trim();
        String found = null;
        
        try{
            ObjectInputStream inputStream = new ObjectInputStream(new FileInputStream("coursename.dat"));
            try{
                while(found == null){
                    String courseCode = inputStream.readUTF();
                    String courseName = inputStream.readUTF();
                    if(courseCode.equalsIgnoreCase(search)){
                        found = courseName;
                    }
                }
            }catch(EOFException e){
                //the end of file
            }
            inputStream.close();
            
        }catch(FileNotFoundException e){
            System.out.println("coursename.dat was not found.");
            return;
        }catch(IOException e){
            System.out.println("Problem with file input.");
            return;
        }
        
        if(found!=null){
            System.out.println("Course name: "+found);
        }else{
            System.out.println("No course with code "+search+" in coursename.dat");
        }
    }
}  