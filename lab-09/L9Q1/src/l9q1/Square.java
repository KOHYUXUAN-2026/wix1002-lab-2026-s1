/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package l9q1;

import java.util.Scanner;

public class Square extends Shape{
    private double side;
   
    
    public Square(){
        super("Square");
    }
    
    public void input(Scanner sc){                      
        System.out.print("Enter square side length: ");
        side = sc.nextDouble();
    }
    
    public void compute(){
        setPerimeter(4*side);
        setArea(side*side);
    }
}
