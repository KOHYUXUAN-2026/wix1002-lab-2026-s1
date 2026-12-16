/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l8q3;

import java.util.Scanner;

public class WeightCalculator {
    
    private int age;
    private double height;//in cm
    
    public void input(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Age: ");
        age = sc.nextInt();
        System.out.print("Height (cm): ");
        height = sc.nextDouble();
    }
    
    public double calculateWeight(){
        return (height - 100 + age / 10.0) * 0.9;
    }
    
    public void display(){
        System.out.println("Age: " + age);
        System.out.println("Height: " + height + " cm");
        System.out.printf("Recommended weight: %.2f kg%n", calculateWeight());
    }
    
}
