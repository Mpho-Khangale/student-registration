/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package prog5121_poe;
import javax.swing.JOptionPane;

/**
 *
 * @author khang
 */
public class PROG5121_poe {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Registration call_1 = new Registration();
        Login call_2 = new Login();
        Task call_3 = new Task();
        
        JOptionPane.showMessageDialog(null, "Welcome to EasyKanban" );
        
        call_1.RegisterName();
        call_1.RegisterSurname();
        call_1.userName();
        call_2.checkUserName();
        call_1.passWord();
        call_2.checkPasswordComplexity();
        call_2.registerUser(true, true);
        
        if(call_2.loginUser())
        {
            System.out.println("Welcome "+ call_1.registredName()+","+call_1.registredSurname() + " it is great to see you again");
        
        String option;
        option = JOptionPane.showInputDialog(null, "Please pick an option. \n"+
                "1) Add Tasks \n"+
                "2) Show Finished Tasks \n"+
                "3) Longest Duration Class \n"+
                "4) Search for Task \n"+
                "5) Search for Developer \n"+
                "6) Delete a Task \n"+
                "7) Show report \n"+
                "8) Quit \n");
        switch(option)
        {
            case "1":
                call_3.tasks();
                call_3.checkTaskDescription();
                call_3.taskID();
                call_3.returnTotalHours();
                call_3.printTaskDetails();
                break;
            case "2":
                call_3.doneTasks();
                break;
            case "3":
                call_3.longestDuration();
                break;
            case "4":
                call_3.searchTask();
                break;
            case "5":
                call_3.searchDeveloperTasks();
                break;
            case "6":
                call_3.deleteTask();
                break;
            case "7":
                call_3.report();
                break;
            case "8":
                System.exit(0);
                break;     
        }
        }
        else
        {
            System.out.println("Username or password incorrect");
        }
    }
    
}
