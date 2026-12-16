/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l8q7;

/**
 *
 * @author yuxuankoh
 */
public class Money {

    private static final int[] VALUES ={10000,5000,1000,500,100,50,20,10,5};
    private static final String[] NAMES={"RM100","RM50","RM10","RM5","RM1","50 sen","20 sen","10 sen","5 sen"};
    private int sen;
    
    public Money(double amount){
        // Convert RM to sen (multiply by 100).
        // Math.round() avoids floating-point precision problems
        // and converts the result to the nearest whole number.
        // Then round() adjusts the amount to the nearest 5 sen.
        sen = round((int)Math.round(amount*100));
    }
    
    private static int round(int s){
        int last =s%10;
        int base = s-last;
        if(last<=2){
            return base; //0.11,0.12 ->0.10
        }else if(last<=7){
            return base+5;  //0.13,0.14,0.16,0.17 ->0.15
        }else{
            return base+10; //0.18,0.19 ->0.20
        }
    }
    
    public double getAmount(){
        return sen/100.0;
    }
    
    public Money add(Money other){
        // Create a new Money object to store and return the result
        return new Money((sen+other.sen)/100.0); //new Money() will round the result
    }
    
    public Money subtract(Money other){
        return new Money((sen-other.sen)/100.0);
    }
    
    public void display(){
        System.out.printf("RM %.2f:",getAmount());
        int left = sen;
        for (int i = 0; i < VALUES.length; i++) {
            int count = left / VALUES[i];
            left %= VALUES[i];
            if (count > 0) {
                System.out.print("  " + NAMES[i] + " x " + count);
            }
        }
        System.out.println();
    }
    
}
