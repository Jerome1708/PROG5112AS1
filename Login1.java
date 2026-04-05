/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.login1;

/**
 *
 * @author lab_services_student
 */
public class Login1 {

      
    private String registeredUsername;
    private String registeredPassword;
    private String registeredFirstName;
    private String registeredLastName;
    private String registeredCellNumber;
    
    public Login1() {
        this.registeredUsername = "";
        this.registeredPassword = "";
        this.registeredFirstName = "";
        this.registeredLastName = "";
        this.registeredCellNumber = "";
    }
    
    public String Login_AS1(String firstName, String lastName, String username,
                           String password, String cellNumber) {
        
        this.registeredFirstName = firstName;
        this.registeredLastName = lastName;
        
        boolean validUsername = checkUserName(username);
        boolean validPassword = checkPasswordComplexity(password);
        
        if (validUsername && validPassword) {
            this.registeredUsername = username;
            this.registeredPassword = password;
            this.registeredCellNumber = cellNumber;
            return "Welcome " + firstName + " " + lastName + ", it is great to see you.";
        } else if (!validUsername) {
            return "Username is not correctly formatted; please ensure that " +
                   "your username contains an underscore and is no more than " +
                   "5 characters long.";
        } else {
            return "Password is not correctly formatted; please ensure that " +
                   "the password contains at least eight characters, a capital " +
                   "letter, a number, and a special character.";
        }
    }
    
    public boolean checkUserName(String username) {
        return username.contains("_") && username.length() <= 5;
    }
    
    public boolean checkPasswordComplexity(String password) {
        if (password.length() < 8) {
            return false;
        }
        
        boolean hasCapital = false;
        boolean hasNumber = false;
        boolean hasSpecial = false;
        
        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);
            
            if (Character.isUpperCase(c)) {
                hasCapital = true;
            }
            if (Character.isDigit(c)) {
                hasNumber = true;
            }
            if (!Character.isLetterOrDigit(c)) {
                hasSpecial = true;
            }
        }
        
        return hasCapital && hasNumber && hasSpecial;
    }
    
    public boolean checkCellPhoneNumber(String cellNumber) {
        String regex = "^(\\+27|27)[0-9]{9}$";
        return cellNumber.matches(regex);
    }
    
    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        Login1 login = new Login1();
        
        System.out.println("==================================================");
        System.out.println("   WELCOME TO THE REGISTRATION SYSTEM");
        System.out.println("==================================================");
        
        System.out.print("\nEnter First Name: ");
        String firstName = scanner.nextLine();
        
        System.out.print("Enter Last Name: ");
        String lastName = scanner.nextLine();
        
        System.out.print("Enter Username (must contain _ and be max 5 chars): ");
        String username = scanner.nextLine();
        
        System.out.print("Enter Password (8+ chars, 1 capital, 1 number, 1 special): ");
        String password = scanner.nextLine();
        
        System.out.print("Enter Cell Phone Number (e.g., +27831234567): ");
        String cellNumber = scanner.nextLine();
        
        System.out.println("\n==================================================");
        System.out.println("   REGISTRATION RESULT");
        System.out.println("==================================================");
        
        String registrationResult = login.Login_AS1(firstName, lastName, username, password, cellNumber);
        System.out.println(registrationResult);
        
        scanner.close();
    
    }
    }
        
    

