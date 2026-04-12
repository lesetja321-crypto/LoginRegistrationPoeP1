

package com.mycompany.loginregpoep1;

import java.util.Scanner;

public class LoginRegPoeP1 {

   public static void main(String[] args) {

        //this set boolean values to false 
        boolean checkUsername = false;
        boolean checkPasswordComplexity = false;
        boolean checkCellPhoneNumbers = false;
        Scanner input = new Scanner(System.in);
       

//User registration and welcoming 
        System.out.println("        ==========");
        System.out.println("         Welcome");
        System.out.println("        ==========");
        System.out.println("******Registration******");
        System.out.print("Enter your first name : >>");
        String Firstname = input.nextLine();
        System.out.print("Enter your last name :>>");
        String Lastname = input.nextLine();
        System.out.print("Create a username(That contains a maximum of 5 character and a underscore _ ) : >>");
        String Username = input.nextLine();
        System.out.print("Create a password (That contains a minimum of eight characters , one capital letter , numbers and one special character) : >>");
        String Password = input.nextLine();
        System.out.print("Enter your Phone number(That contains +27 followed by 9 digits) : >>");
        String PhoneNumber = input.nextLine();
        
//Object declarations for the LoginLogicPoeP1 file
     LoginLogicP1  Logic = new LoginLogicP1(Firstname, Lastname, Username, Password, PhoneNumber);
//Checks username
        if (Logic.checkUserName(Username)) {
            checkUsername = true;
            System.out.println("Username successfully captured.");
        } else {
            System.out.println("Username is not correctly formatted, please ensure that your username contains an underscore and is at least five characters in length");
        }
        //Checks password 
        if (Logic.checkPasswordComplexity(Password)) {
            checkPasswordComplexity = true;
            System.out.println("Password successfully captured");
        } else {
            System.out.println("Password is not correctly formatted, please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.");
        }
        //checks cellphonenumbers
            if (Logic.checkCellPhoneNumbers(PhoneNumber)) {
                checkCellPhoneNumbers = true;
                System.out.println("Cell phone number successfully added.");
            } else {
                System.out.println("Cell phone number incorrectly formatted or does not contain international code.");
            }
             
            //Register user 
            String Registration = Logic.registerUser(Username, Password);
            System.out.println(Registration);

            //Accepts the registered user so they can Login
            System.out.println("******LOGIN******");
            System.out.print("Username: >>");
            String loginUsername = input.nextLine();
            System.out.print("Password: >>");
            String loginPassword = input.nextLine();
            
//Aprrove the login detail from registration such as username and password
            String loginStatus = Logic.returnLoginStatus(loginUsername, loginPassword);
            System.out.println(loginStatus);
//Also welcomes the user or checks if the user add the correct login details based on theyre registration 
            if (loginStatus.startsWith("Welcome")) {
                System.out.println("\n Login Sucessfully captured .");
            } else {
                System.out.println("\n Login Failed.");
            }

        

    }
}
