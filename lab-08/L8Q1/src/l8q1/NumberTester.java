/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package l8q1;


public class NumberTester {
    
    public static void main(String[] args) {
        Number a = new Number();          // 10 random integers from 0 to 100
        Number b = new Number(5);         // 5 random integers from 0 to 100
        Number c = new Number(4, 50);     // 4 random integers from 0 to 50
        System.out.println("--- a ---");
        a.display();
        System.out.println("--- b ---");
        b.display();
        System.out.println("--- c ---");
        c.display();
    }

}
