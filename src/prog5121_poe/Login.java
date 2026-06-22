/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package prog5121_poe;

/**
 *
 * @author khang
 */
public class Login {
    Registration take = new Registration();
    
    public Boolean checkUserName()
    {
        boolean me = true;
        if(take.userName().length() <= 5 && take.userName().contains("_"))
        {
        me = true;
            //System.exit(0);
        }else
        {
            me = false;
        }
        return me;
    }
    public Boolean checkPasswordComplexity()
    {
        //
        boolean t = true;
        if(take.passWord().length() < 9 && take.passWord().matches(".*[A-Z]*.") && take.passWord().matches(".*\\d*.") && take.passWord().matches(".*[^A-Za-z0-9]*."))
        {
            t = true;
            System.out.println("");
        }else
        {
            t = false;
        }
        return t;
    }
    public void registerUser(boolean me, boolean t)
    {
        if(me && t)
        {
            System.out.println("Registration successful");
        }else
        {
            System.out.println("Username incorrectly formatted or password does not meet complexity requirements!");
        }
    }
    public Boolean loginUser()
    {
        boolean o = true;
        if(take.userName().equals(take.savedUsername()) && take.passWord().equals(take.savedPassword()) )
        {
            o = true;
            System.out.println("Login successful");
        }
        else
        {
            o = false;
            System.out.println("Username or password incorrect");
        }
        return o;
    }
    public void returnLoginStatus(boolean o)
    {
        if(o)
        {
            System.out.println("Login successful");
        }else
        {
            System.out.println("Login unsuccessful");
        }
        
    }
    
}
