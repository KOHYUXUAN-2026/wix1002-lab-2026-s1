/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package l8q2;

public class BankAccountTester {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount("Nur Aina", "040506-14-1234", 500);
        acc.displayBalance();
        acc.deposit(250.50);
        acc.withdraws(1000);
        acc.withdraws(120);
        acc.deposit(-5);
        acc.displayBalance();
    }
}
