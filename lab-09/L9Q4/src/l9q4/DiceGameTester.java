/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package l9q4;

import java.util.Random;

public class DiceGameTester {
    public static void main(String[] args) {
        
        // Check whether the user provided a seed value
        // The same seed produces the same sequence of random numbers
        // If no seed is provided, Java chooses the starting seed automatically
        // The results will usually be different each time the program runs
        Random dice = args.length > 0 ? new Random(Long.parseLong(args[0])) : new Random();

        System.out.println("=== Game 1: two dice, doubles roll again, 100 or more wins ===");
        DiceGame game1 = new TwoDiceGame("Aina", "Ben", dice);
        game1.play();

        System.out.println();
        System.out.println("=== Game 2: one dice, 6 rolls again, exactly 100 wins ===");
        DiceGame game2 = new OneDiceGame("Aina", "Ben", dice);
        game2.play();
    }
}
