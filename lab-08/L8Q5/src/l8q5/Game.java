/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l8q5;

import java.util.Random;

public class Game {
    private static final Random GENERATOR = new Random();
    private String name;
    private int position =0;
    
    public Game(String name){
        this.name = name;
    }
    
    public int move(){
        int roll = GENERATOR.nextInt(6)+1;
        position+=roll;
        return roll;
    }
    
    public String getName(){
        return name;
    }
    
    public int getPosition(){
        return position;
    }
    
    public boolean hasWon(){
        return position>=100;
    }
    
}
