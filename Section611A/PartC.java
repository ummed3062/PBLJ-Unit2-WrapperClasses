import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class PartC {
    

    public static void main(String[] args) {
        add();
    }

    static void add(){

        Scanner sc = new Scanner(System.in);
        int id = sc.nextInt();
        sc.nextLine();
        String name = sc.nextLine();

        String FILE_NAME = "StData.txt";
        
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true));)  {
            
            // Writing employee details to file
            writer.write(id + "," + name);
            writer.newLine();
            System.out.println("Student added successfully!");
        } catch (IOException e) {
            e.printStackTrace();
        }
        // finally{
        //     try {
        //         writer.close();
        //     } catch (Exception e) {
        //         // TODO: handle exception
        //     }
            
        // }
    }


}
