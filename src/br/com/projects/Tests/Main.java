package br.com.projects.Tests;

import br.com.projects.Classes.Tasks;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Tasks task = new Tasks();
        while(true){
            System.out.println("""
                    Menu\
                    
                    ----------------------------------\
                    
                     1 - Add Tasks\
                    
                     2 - Remove Tasks\
                    
                     3 - List Tasks\
                    
                     4 - Tasks in the Alphabetical Order\
                    
                     0 - Exit
                    """);
            System.out.print("Input: ");
            int option = input.nextInt();
            switch(option){
                case 1:
                    task.addTask();
                    break;
                case 2:
                    task.removeTask();
                    break;
                case 3:
                    task.listTasks();
                    break;
                case 4:
                    task.listAlphabetical();
                    break;
                case 0:
                    System.out.println("Exiting...");
                    input.close();
                    return;
                default:
                    System.out.println("Invalid option! Please try again.");
            }
        }
    }
}
