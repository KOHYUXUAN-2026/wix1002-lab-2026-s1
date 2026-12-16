/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l8q2;


public class BankAccount {

   private String name;
   private String icOrPassport;
   private double balance;
   
   public BankAccount(String name,String icOrPassport,double balance){
       this.name = name;
       this.icOrPassport = icOrPassport;
       this.balance = balance>0? balance:0;
   }
   
   public void deposit(double amount){
       if(amount<=0){
           System.out.println("A deposit must be more than RM 0.00.");
       }else{
           balance +=amount;
           System.out.printf("Deposited RM %.2f%n",amount); 
       } 
   }
   
   public void withdraws(double amount){
       if (amount <= 0) {
           System.out.println("A withdrawal must be more than RM 0.00.");
       }else if (amount > balance) {
           System.out.printf("Cannot withdraw RM %.2f: the balance is only RM %.2f%n", amount, balance);
       }else{
           balance -=amount;
           System.out.printf("Withdrew RM %.2f%n",amount); 
       } 
   }
   
   public double getBalance(){
       return balance;
   }
   
   public void displayBalance(){
       System.out.printf("%s (%s): current balance RM %.2f%n", name, icOrPassport, balance);
   }

}
