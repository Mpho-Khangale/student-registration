/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package prog5121_poe;
import java.util.Scanner;
import javax.swing.JOptionPane;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author khang
 */
public class Task {
    List<String> names;
    List<String> developers;
    List<String> id_s;
    List<Integer> durations;
    List<String> statuses;
    List<String> descriptions;
    List<Integer> tasks;
    
    int noTasks = 0;
    
    /*String one = "To do";
    String two = "Done";
    String three = "Doing";*/
    
    String name;
    String description;
    String devDetails;
    int duration;
    String status;
    
    String id;
    int totalHours;
    
    Scanner enter = new Scanner(System.in);
    public void tasks()
    {
        names = new ArrayList<>();
        developers = new ArrayList<>();
        durations = new ArrayList<>();
        statuses = new ArrayList<>();
        descriptions = new ArrayList<>();
        tasks = new ArrayList<>();
        
        System.out.println("How many tasks will you create?");
        noTasks = enter.nextInt();
        tasks.add(noTasks);
        for(int i = 0; i < noTasks; i++)
        {
            System.out.println("Enter the name of the task");
            name = enter.next();
            names.add(name);
            
            System.out.println("Enter task description");
            description = enter.next();
            descriptions.add(description);
            
            System.out.println("Enter developer's first and lastname");
            devDetails = enter.next();
            developers.add(devDetails);
            
            System.out.println("Enter the task's duration in hours");
            duration = enter.nextInt();
            durations.add(duration);
            
            
            System.out.println("Enter the task status \n"+
                    "1. To do \n"+
                    "2. Done \n"+
                    "2. Doing \n");
            status = enter.next();
            statuses.add(status);
        }
    }
    public boolean checkTaskDescription()
    {
        boolean check = true;
        if(description.length() > 50)
            {
                check = false;
                System.out.println("Please enter a description of less than 50 characters");
                System.out.println("Enter task description");
                description = enter.next();
            }
        else
        {
            System.out.println("Task successfuly captured \n");
            check = true;
        }
        return check;
    }
    public String taskID()
    {
        id_s = new ArrayList<>();
        id = name+";"+ noTasks+";";
        id_s.add(id);
        return id;
    }
    public int returnTotalHours()
    {
        totalHours = duration;
        return totalHours;
    }
    public void doneTasks()
    {
        for(int i = 0; i < names.size(); i++)
        {
            while(statuses.get(i).equalsIgnoreCase("done"))
        {
            System.out.println("Finished tasks \n"+
                    "Developer: " + developers.get(i) + "\n"+
                    "Task name: " + names.get(i) + "\n"+
                    "Task duration: " + durations.get(i));
        }
        }
    }
    public void longestDuration()
    {
        int longest = 0;
        int durationIndex = -1;
        durations = new ArrayList<>();
        for(int i = 0; i < durations.size(); i++)
        {
            if(durations.get(i) > longest)
            {
                longest = durations.get(i);
                durationIndex = i;
            }
        }
        if(durationIndex != -1)
        {
            System.out.println("Task developer and duration of longest task duration \n"+
                    developers.get(durationIndex) + "\n"+
                    durations.get(durationIndex));
        }
        
    }
    public void searchTask()
    {
        boolean found = false;
        System.out.println("Enter task name");
        String searchTaskName = enter.next();
        for(int i = 0; i < names.size(); i++)
        {
            if(names.get(i).equalsIgnoreCase(searchTaskName))
            {
                System.out.println("Task name: " + names.get(i) + "\n"+
                        "Developer: " + developers.get(i) + "\n"+
                        "Status: " + statuses.get(i) );
                found = true;
            }else
            {
                System.out.println("Incorrect Task name.");
            }
        }
        if(!found)
        {
            System.out.println("Task not found!!");
        }
    }
    public void searchDeveloperTasks()
    {
        boolean found = false;
        System.out.println("Enter developer name and surname");
        String devName_Surname = enter.next();
        for(int i = 0; i <developers.size(); i++)
        {
            if(developers.get(i).equalsIgnoreCase(devName_Surname))
            {
                System.out.println("Task assigned to" + devName_Surname + "\n"+
                        "Task name: " + names.get(i) + "\n"+
                        "Status: " + statuses.get(i) +"\n");
                found = true;
            }else
            {
                System.out.println("Incorrect developer name and surname.");
            }
        }
        if(!found)
        {
            System.out.println("No tasks assigned to the developer");
        }
        
    }
    public void deleteTask()
    {
        System.out.println("Enter the task name you wish to delete");
        String delete = enter.next();
        for(int i = 0; i <names.size(); i++)
        {
            if(names.get(i).equalsIgnoreCase(delete))
            {
                id_s.remove(i);
                names.remove(i);
                descriptions.remove(i);
                developers.remove(i);
                durations.remove(i);
                statuses.remove(i);
                System.out.println("Task deleted.");
            }
        }
    }
    public void printTaskDetails()
    {
        JOptionPane.showMessageDialog(null, "Task Name: " + name + "\n"+
                "Task Number: " + noTasks + "\n"+
                "Task Description: " + description + "\n"+
                "Developer Detals: " + devDetails + "\n"+
                "Task Duration: " + duration + "\n"+
                "Task ID: " + id + "\n"+
                "Task Status: " + status + "\n"+
                "Total number of hours for tasks: " + totalHours + "\n");
    }
    public void report()
    {
        System.out.println("-----------------------------------");
        for(int i = 0; i < tasks.size(); i++)
        {
            System.out.println("Tasks Report \n"+
                    "Task Name: " + names.get(i) + "\n"+
                    "Task Number: " + tasks.get(i) + "\n"+
                "Task Description: " + descriptions.get(i) + "\n"+
                "Developer Detals: " + developers.get(i) + "\n"+
                "Task Duration: " + durations.get(i) + "\n"+
                "Task ID: " + id_s.get(i) + "\n"+
                "Task Status: " + statuses.get(i) + "\n"+
                "Total number of hours for tasks: " + totalHours + "\n");
        }
        System.out.println("-----------------------------------");
    }
}
