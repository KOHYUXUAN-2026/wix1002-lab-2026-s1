/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package l9q2q3;

import java.util.Scanner;
import java.io.*;

public class Lecturer extends PersonProfile {
    private String fileName;
    private String[] courseCode;
    private String[] courseName;
    private String[] session;
    private int[] semester;
    private int[] creditHours;
    private int[] registeredStudent;
    private int count=0;
    
    public Lecturer(String name,String gender,String birthDate,String fileName){
        super(name,gender,birthDate);
        this.fileName=fileName;
        readCourse();
    }
    
    private void readCourse(){
        try{
            Scanner inputStream = new Scanner(new FileInputStream(fileName));
            int lines =0;
            while(inputStream.hasNextLine()){
                inputStream.nextLine();
                lines++;
            }
            inputStream.close();
            count = lines/6;
            
            courseCode = new String[count];
            courseName = new String[count];
            session = new String[count];
            semester = new int[count];
            creditHours = new int[count];
            registeredStudent = new int[count];
            
            inputStream = new Scanner(new FileInputStream(fileName));
            for(int i=0;i<count;i++){
                courseCode[i] = inputStream.nextLine().trim();
                courseName[i] = inputStream.nextLine().trim();
                session[i] = inputStream.nextLine().trim();
                semester[i] = Integer.parseInt(inputStream.nextLine().trim());
                creditHours[i] = Integer.parseInt(inputStream.nextLine().trim());
               registeredStudent[i] = Integer.parseInt(inputStream.nextLine().trim());
            }
            inputStream.close();
        }catch(FileNotFoundException e){
            System.out.println(fileName + " was not found");
            count = 0;
        }
    }
    
    public static double computeHours(int registeredStudent,int creditHours){
        if(registeredStudent>=150){
            return creditHours*3;
        }else if (registeredStudent >= 100) {
            return creditHours * 2;
        } else if (registeredStudent>= 50) {
            return creditHours * 1.5;
        } else {
            return creditHours * 1;
        }
    }
    
    @Override
    public void display(){
        super.display();
        System.out.printf("%-9s %-35s %-7s %-4s %-7s %-8s %s%n",
                "Code", "Course", "Session", "Sem", "Credit", "Students", "Updated Credit Hours");
        double total = 0;
        for (int i = 0; i < count; i++) {
            double updated = computeHours(registeredStudent[i],creditHours[i]);
            total += updated;
            System.out.printf("%-9s %-35s %-7s %-4d %-7d %-8d %.1f%n",
                    courseCode[i], courseName[i], session[i], semester[i],
                    creditHours[i], registeredStudent[i], updated);
        }
        System.out.printf("Total updated credit hours: %.1f%n", total);
        
    }
    
}
