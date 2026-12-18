/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package l9q2q3;

import java.io.*;
import java.util.Scanner;

public class Student extends PersonProfile {
    private String fileName;
    private String[] courseCode;
    private String[] courseName;
    private String[] session;
    private int[] semester;
    private int[] mark;
    private int count;  //number of courses

    //constructor with student profile and file input name
    public Student(String name, String gender, String birthDate, String fileName) {
        super(name, gender, birthDate);
        this.fileName = fileName;
        readCourses();
    }
    
    private void readCourses() {
        try {
            //count lines to initialise array size
            Scanner inputStream = new Scanner(new FileInputStream(fileName));
            int lines = 0;
            while (inputStream.hasNextLine()) {
                inputStream.nextLine();
                lines++;
            }
            inputStream.close();
            
            count = lines / 5;
            
            courseCode = new String[count];
            courseName = new String[count];
            session = new String[count];
            semester = new int[count];
            mark = new int[count];
            
            // read each course.
            inputStream = new Scanner(new FileInputStream(fileName));
            for (int i = 0; i < count; i++) {
                courseCode[i] = inputStream.nextLine().trim();
                courseName[i] = inputStream.nextLine().trim();
                session[i] = inputStream.nextLine().trim();
                semester[i] = Integer.parseInt(inputStream.nextLine().trim()); //convert String to integer
                mark[i] = Integer.parseInt(inputStream.nextLine().trim());
            }
            inputStream.close();
            
        } catch (FileNotFoundException e) {
            System.out.println(fileName + " was not found");
            count = 0;
        }
        
    }
    
    public static String getGrade(int mark) {
        if (mark >= 85) {
            return "A";
        } else if (mark >= 75) {
            return "A-";
        } else if (mark >= 70) {
            return "B+";
        } else if (mark >= 65) {
            return "B";
        } else if (mark >= 60) {
            return "B-";
        } else if (mark >= 55) {
            return "C+";
        } else if (mark >= 50) {
            return "C";
        } else if (mark >= 45) {
            return "D";
        } else if (mark >= 35) {
            return "E";
        } else {
            return "F";
        }
    }
    
    @Override
    public void display() {
        super.display();        //display profile
        System.out.printf("%-9s %-35s %-7s %-4s %-5s %s%n","Code", "Course", "Session", "Sem", "Mark", "Grade");
        for (int i = 0; i < count; i++) {
            System.out.printf("%-9s %-35s %-7s %-4d %-5d %s%n",
                    courseCode[i], courseName[i], session[i], semester[i], mark[i], getGrade(mark[i]));
        }
    }
}
