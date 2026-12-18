/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l9q2q3;


public class PersonProfile {

    private String name;
    private String gender;
    private String birthDate;
    
    public PersonProfile(String name,String gender,String birthDate){
        this.name = name;
        this.gender = gender;
        this.birthDate = birthDate;
    }
    
    public void display(){
        System.out.println("Name: " + name);
        System.out.println("Gender: " + gender);
        System.out.println("Date of birth: " + birthDate);
    }
      
}
