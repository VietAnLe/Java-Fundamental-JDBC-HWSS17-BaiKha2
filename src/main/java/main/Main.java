package main;

import service.TaskManagement;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        TaskManagement tm =
                new TaskManagement();

        while (true) {

            System.out.println("\n===== TO DO LIST =====");

            System.out.println("1. Add Task");
            System.out.println("2. List Tasks");
            System.out.println("3. Update Status");
            System.out.println("4. Delete Task");
            System.out.println("5. Search Task");
            System.out.println("6. Statistics");
            System.out.println("0. Exit");

            try {
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1 -> {
                        System.out.print("Task name: ");
                        String name = sc.nextLine();
                        System.out.print("Status: ");
                        String status = sc.nextLine();
                        tm.addTask(name, status);
                    }

                    case 2 -> tm.listTasks();

                    case 3 -> {
                        System.out.print("ID: ");
                        int id = Integer.parseInt(sc.nextLine());
                        System.out.print("New status: ");
                        String status =sc.nextLine();
                        tm.updateTaskStatus(id, status);
                    }

                    case 4 -> {
                        System.out.print("ID: ");
                        int id = Integer.parseInt(sc.nextLine());
                        tm.deleteTask(id);
                    }

                    case 5 -> {
                        System.out.print("Keyword: ");
                        String keyword = sc.nextLine();
                        tm.searchTaskByName(keyword);
                    }

                    case 6 ->
                        tm.taskStatistics();

                    case 0 -> {
                        System.exit(0);
                    }

                    default ->
                            System.out.println("Lựa chọn không hợp lệ!");
                }

            } catch (NumberFormatException e) {

                System.out.println("Vui lòng nhập số!");

            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
