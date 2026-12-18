/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package l9q1;

import java.util.Scanner;
public class ShapeTester {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);   // one Scanner shared by all inputs

        Rectangle r = new Rectangle();
        r.input(sc);  //pass Scanner object to input()method
        r.compute();

        Square s = new Square();
        s.input(sc);
        s.compute();

        Circle c = new Circle();
        c.input(sc);
        c.compute();

        System.out.println();
        r.display();     // display() is inherited from Shape
        s.display();
        c.display();
    }
}
