/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l9q4;

import java.util.Random;

public class DiceGame {

    private Random dice;
    protected String[] players;   //protected because child classes need to use
    protected int[] scores;

    public DiceGame(String player1, String player2, Random dice) {
        players = new String[] {player1, player2};  //store the player name in an array
        scores = new int[2]; // Create an integer array for the players' scores
        this.dice = dice; // Receive the Random object from the tester
    }

    protected int roll() {
        return dice.nextInt(6) + 1;
    }

    // The base game: roll one dice and score it.
    protected void takeTurn(int p) {
        int r = roll();
        scores[p] += r;
        System.out.println(players[p] + " rolls " + r + " -> " + scores[p]);
    }

    protected boolean hasWon(int p) {
        return scores[p] >= 100;
    }

    // Plays until a player wins, and returns the winner's name.
    public String play() {
        int p = 0;  //0-first player
        while (true) {
            takeTurn(p);
            if (hasWon(p)) {
                System.out.println(players[p] + " wins with " + scores[p] + " points!");
                return players[p];
            }
            p = 1 - p;  // switch player
        }
    }
    
}
