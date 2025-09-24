
import java.util.ArrayList;
import java.util.Scanner;
public class PartA {
    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        ArrayList<String> list = new ArrayList<>();

        for(int i=0; i<3;i++){
            System.out.println("Please Enter the Value");
            String strNum = sc.nextLine();
            list.add(strNum);
        }
        System.out.println(list);

        int sum = 0;

        for (String val : list) {
            sum += Integer.parseInt(val); // Autoboxing => Object to premitive 
        }
        System.out.println(sum);
    }
}
