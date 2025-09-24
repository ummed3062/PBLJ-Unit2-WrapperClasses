package Practice1.PartC;

import java.io.*;
import java.util.Scanner;

public class EmployeeManagement {
    static final String FILE_NAME = "employees.txt";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Employee Management System ---");
            System.out.println("1. Add Employee");
            System.out.println("2. Display All Employees");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt(); //1
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    addEmployee(sc);
                    break;
                case 2:
                    displayEmployees();
                    break;
                case 3:
                    System.out.println("Exiting application...");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 3);

        sc.close();
    }

    // Method to add employee
    private static void addEmployee(Scanner sc) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            System.out.print("Enter Employee ID: ");
            String id = sc.nextLine();
            System.out.print("Enter Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Designation: ");
            String designation = sc.nextLine();
            System.out.print("Enter Salary: ");
            String salary = sc.nextLine();

            // Writing employee details to file
            writer.write(id + "," + name + "," + designation + "," + salary);
            writer.newLine();
            System.out.println("Employee added successfully!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Method to display all employees
    private static void displayEmployees() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            System.out.println("\nEmployee Records:");
            while ((line = reader.readLine()) != null) { //20, Ummed Sngh
                String[] data = line.split(","); //  ["20", "Ummed Singh"]
                System.out.println("ID: " + data[0] + ", Name: " + data[1] + ", Designation: " + data[2] + ", Salary: " + data[3]);
            }
        } catch (FileNotFoundException e) {
            System.out.println("No employee records found!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

