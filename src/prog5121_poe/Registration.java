/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package prog5121_poe;
import java.util.Scanner;

/**
 *
 * @author khang
 */
public class Registration {
    private String name;
    private String surname;
    private String username;
    private String password;
    Scanner read = new Scanner(System.in);
    
    public void RegisterName()
    {
        System.out.println("Enter your name:");
        name = read.next();
        System.out.println("Enter your name:");
        name = read.next();
    }
    public String registredName()
    { return name; }
    
    public void RegisterSurname()
    {
        System.out.println("Enter your surname:");
        surname = read.next();
    }
    public String registredSurname()
    { return surname; }
    
    public String userName()
    {
        System.out.println("Enter your username:");
        username = read.next();
        
        if(username.length() <= 5 & username.contains("_"))
        {
            System.out.println("Username successfully captured");
        }else
        {
            System.out.println("Username is not correctly formatted, please ensure that your username contains an underscore"
                    + "and is no more than 5 characters in length.");
            
            System.out.println("Enter your username:");
        username = read.next();
        }
        return username;
    }
    public String savedUsername()
    { return username; }
    
    public String passWord()
    {
        
        System.out.println("Enter your password:");
        password = read.next();
        
        if(password.length() < 9 && password.matches(".*[A-Z]*.") && password.matches(".*\\d*.") && password.matches(".*[^A-Za-z0-9]*."))
        {
            System.out.println("Password successfully captured");
        }else
        {
            System.out.println("Password is not correctly formatted, please ensure that the password contains at least 8 charcters,"
                    + " a capital letter, a number and a special character.");
            
            System.out.println("Enter your password:");
        password = read.next();
        }
        
        return password;
    }
    public String savedPassword()
    { return password; }
}
