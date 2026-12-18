/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package l9q4;

import java.util.Random;

public class OneDiceGame extends DiceGame{
    public OneDiceGame(String player1, String player2, Random dice) {
        super(player1, player2, dice);
    }
    
    @Override
    protected void takeTurn(int p) {
        int first = roll();
        int total = first;
        String detail = "rolls " + first;
        if (first == 6) {
            int second = roll();
            detail += " and " + second;
            if (second == 6) {
                total = 0;
                detail += " (6 again: no score)";
            } else {
                total +=second;
            }
        }
        if (scores[p] + total > 100) {
            detail += " (over 100: not counted)";
        } else {
            scores[p] += total;
        }
        System.out.println(players[p] + " " + detail + " -> " + scores[p]);
    }
    
    @Override
    protected boolean hasWon(int p) {
        return scores[p] == 100;
    }
}
