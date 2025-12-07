package br.com.projects.Classes;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Collections;

public class Tasks {
    Scanner input = new Scanner(System.in);
    ArrayList<String> tasks = new ArrayList<>();

    public void addTask() {
        System.out.println("Input the name of the task: ");
        String newTask = input.nextLine();

        if (tasks.contains(newTask)) {
            System.out.println("Task already exists: " + newTask);
        } else {
            tasks.add(newTask);
            System.out.println("Task added successfully!");
        }
    }

    public void removeTask() {
        System.out.println("Input the name of the task to remove: ");
        String taskToRemove = input.nextLine();

        if (tasks.contains(taskToRemove)) {
            tasks.remove(taskToRemove);
            System.out.println("Task removed successfully!");
        } else {
            System.out.println(taskToRemove + " not found");
        }
    }

    public void listTasks() {
        for(String s : tasks) {
            System.out.println(s);
        }
        System.out.println();
    }

    public void listAlphabetical() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }
        Collections.sort(tasks);

        for(String i : tasks) {
            System.out.println(i);
        }
        System.out.println();


    }
}
