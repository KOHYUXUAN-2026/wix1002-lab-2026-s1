/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package l9q1;

import java.util.Scanner;


public class Circle extends Shape{
    private double diameter;
    
    public Circle(){
        super("Circle");
    }
    
    public void input(Scanner sc){                      
        System.out.print("Enter circle diameter: ");
        diameter = sc.nextDouble();
    }
    
    public void compute(){
        setPerimeter(Math.PI*diameter); //Perimeter =pi*diameter
        setArea(Math.PI*(diameter/2)*(diameter/2)); //area=pi*r^2
    }
}
