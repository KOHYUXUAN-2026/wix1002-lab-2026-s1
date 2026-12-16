/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l8q1;

import java.util.Random;

public class Number {
    
    public static final Random GENERATOR = new Random();
    private int[] items;
    
    public Number(){
        fill(10,100);
    }
    
    public Number(int count) {
        fill(count, 100);
    }
    
    public Number(int count, int max) {
        fill(count, max);
    }
    
    private void fill(int count, int max) {
        items = new int[count];

        for (int i = 0; i < count; i++) {
            items[i] = GENERATOR.nextInt(max + 1);
        }
    }
    
    public static boolean isPrime(int n) {
        if (n < 2) {
            return false; //0 and 1 is not prime
        }

        for (int d = 2; d * d <= n; d++) {
            if (n % d == 0) {
                return false;
            }
        }

        return true;
    }
    
    public static boolean isSquare(int n) {
        int root = (int) Math.round(Math.sqrt(n));
        return root * root == n;
    }
    
    public int getMax() {
        int max = items[0];

        for (int value : items) {
            if (value > max) {
                max = value;
            }
        }

        return max;
    }
    
    public int getMin() {
        int min = items[0];

        for (int value : items) {
            if (value < min) {
                min = value;
            }
        }

        return min;
    }
    
    public double getAverage() {
        int sum = 0;

        for (int value : items) {
            sum += value;
        }

        return (double) sum / items.length;
    }
    
    private void displayList(String label, String kind) {
        System.out.print(label);
        int shown = 0;
        for (int value : items) {
            boolean show = kind.equals("all")
                    || (kind.equals("even") && value % 2 == 0)
                    || (kind.equals("prime") && isPrime(value))
                    || (kind.equals("square") && isSquare(value));
            if (show) {
                System.out.print(" " + value);
                shown++;
            }
        }
        System.out.println(shown == 0 ? " (none)" : "");
    }
    
    public void display() {
        displayList("Numbers:", "all");
        displayList("Even:   ", "even");
        displayList("Prime:  ", "prime");
        displayList("Square: ", "square");

        System.out.println("Maximum: " + getMax());
        System.out.println("Minimum: " + getMin());
        System.out.printf("Average: %.2f%n", getAverage());
    }
 
}
