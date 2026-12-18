/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package l9q1;

import java.util.Scanner;

public class Rectangle extends Shape {
    private double length;
    private double width;
   
    
    public Rectangle(){
        super("Rectangle");
    }
    
    public void input(Scanner sc){   //Receive Scanner object from tester,use it to read the input                 
        System.out.print("Enter rectangle length: ");
        length = sc.nextDouble();
        System.out.print("Enter rectangle width: ");
        width = sc.nextDouble();
    }
    
    public void compute(){
        setPerimeter(2*(length+width));
        setArea(length*width);
    }
}
