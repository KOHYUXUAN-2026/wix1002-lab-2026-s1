/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package l8q5;


public class GameTester {
    public static void main(String[] args){
        Game[] player={new Game("Chen"),new Game("Amy")};
        Game winner = null;
        int round =0;
        while(winner==null){
            round++;
            System.out.print("Round "+round+":");
            for(int i=0;i<player.length&&winner==null;i++){
                int roll =player[i].move();
                System.out.print(" "+player[i].getName()+" rolls "+roll+" -> "+player[i].getPosition());
                if(player[i].hasWon()){
                   winner = player[i]; 
                }
            }
            System.out.println();   
        }
        System.out.println(winner.getName()+" reaches "+winner.getPosition()+" and wins!");
    }
}
