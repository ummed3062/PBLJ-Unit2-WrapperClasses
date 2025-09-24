package Demo;

import java.io.FileReader;
import java.io.FileWriter;
import java.util.concurrent.ExecutionException;

public class Part3 {
    
    public static void main(String[] args) {
        try(FileWriter file = new FileWriter("demo.txt");
        FileReader reader = new FileReader("demo.txt");){
            file.write("Hi Ummed this side");
            int i = 1;
            String str = "";
            while (i<10) {
                str += (char)reader.read();
                i++;
            }
            System.out.println(str);
            
        }catch(Exception e){
            System.out.println(e.getMessage());
        }


        // }finally{
        //     try {
        //         file.close();
        //     } catch (Exception e) {
        //         // TODO: handle exception
        //     }
           
        // }
       
    }
}
