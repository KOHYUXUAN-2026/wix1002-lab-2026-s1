/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l8q4;

import java.util.Scanner;
public class Fraction {
    private int numerator;
    private int denominator =1;

    public void input(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Numerator: ");
        setNumerator(sc.nextInt());
        System.out.print("Denominator: ");
        int d = sc.nextInt();
        
         // Keep asking until the denominator is not zero
        while(d==0){
            System.out.print("The denominator cannot be 0. Enter again: ");
            d = sc.nextInt();
        }
        setDenominator(d);
    }
    
    public void setNumerator(int numerator){
        this.numerator = numerator;
    }
    
    public void setDenominator(int denominator){
        
        // Refuses 0 because a fraction cannot have a zero denominator
        if(denominator!=0){
            this.denominator = denominator;
        }
    }
    
    public int getNumerator() {
        return numerator;
    }

    public int getDenominator() {
        return denominator;
    }
    
    public static int gcd(int a,int b){
        
        // Convert negative numbers to positive numbers
        a = Math.abs(a);
        b = Math.abs(b);
        
         // Repeat until the remainder becomes zero
        while(b!=0){
            int remainder = a%b;
            a = b;
            b = remainder;
        }
        return a;
    }
    
    public void display(){
        int g = gcd(getNumerator(),getDenominator());
        int n = getNumerator()/g;
        int d = getDenominator()/g;
        if(d<0){
            n=-n; //put the negative sign at numerator
            d=-d; //eliminate the negative sign at denominator
        }
        System.out.println(getNumerator()+"/"+getDenominator()+" in lowest terms: "+n+"/"+d);
    }
}
