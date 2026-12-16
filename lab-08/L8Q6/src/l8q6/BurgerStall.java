/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l8q6;

public class BurgerStall {
    private String id;
    private int numBurger;
    private static int total=0;
    
    public BurgerStall(String id){
        this.id=id;
        this.numBurger=0;
    }
    
    public void sold(int burgers){
        if(burgers>0){
            numBurger+=burgers;
            total+=burgers;
        }
    }
    
    public String getId(){
        return id;
    }
    
    public int getNumBurger(){
        return numBurger;
    }
    
    public static int getTotal(){
        return total;
    }
    
    public void display(){
        System.out.println("Stall "+id+": "+numBurger+" burgers");
    }
}
