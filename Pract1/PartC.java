package Pract1;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class PartC {

    static final String FILE_NAME = "employees.txt";
    
    public static void main(String[] args) {
        add();
    }

    static void add(){
    
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true));)  {
            
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter Employee ID: ");
            String id = sc.nextLine();
            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            // Writing employee details to file
            writer.write(id + "," + name);
            writer.newLine();
            System.out.println("Employee added successfully!");
        } catch (IOException e) {
            e.printStackTrace();
        }
        
        // finally{
        //     try{
        //         writer.close();
        //     }catch(Exception e){
        //         System.out.println(e.getMessage());
        //     }
          

        // }
    }
}
