/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package l8q6;


public class BurgerStallTester {
    public static void main(String[] args){
        BurgerStall stall1 = new BurgerStall("B01");
        BurgerStall stall2 = new BurgerStall("B02");
        BurgerStall stall3 = new BurgerStall("B03");
        stall1.sold(10);
        stall2.sold(12);
        stall3.sold(14);
        stall1.sold(4);
        stall2.sold(4);
        stall3.sold(4);
        stall1.display();
        stall2.display();
        stall3.display();
        System.out.println("All stalls: "+BurgerStall.getTotal()+" burgers");
    }
}
