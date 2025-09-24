package Sec613B;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.util.Scanner;

public class PartC {
    
    public static void main(String[] args) {
        add();

    }

    static void add(){
        Scanner sc = new Scanner(System.in);

        System.out.println("Please Enter Value");
        int id = sc.nextInt();
        sc.nextLine();
        String name = sc.nextLine();
        
        try( BufferedWriter writerObj  = new BufferedWriter(new FileWriter("data.txt", true));) {
          
            
            writerObj.write("Id: " + id+ " Name: "+ name);
        } catch (Exception e) {
            // TODO: handle exception
        }
        // finally{

        //     try {
        //         writerObj.close(); 
        //     } catch (Exception e) {
        //         // TODO: handle exception
        //     }
            
            
        // }

    }
}
