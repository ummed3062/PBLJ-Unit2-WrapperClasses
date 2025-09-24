package Demo;

import java.util.ArrayList;
import java.util.Scanner;

public class PartA {
    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        ArrayList<String> list = new ArrayList<>();
        for(int i = 0; i<3;i++){
            list.add(sc.nextLine());
        }
        System.out.println(list);

        int sum = 0;
        for(String val: list){
            sum += Integer.parseInt(val);
        }
        System.out.println("Sum: "+ sum);
    }
}
