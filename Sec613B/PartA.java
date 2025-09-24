package Sec613B;

import java.util.ArrayList;
import java.util.Scanner;

public class PartA {
    
    public static void main(String[] args) {
        

        Scanner sc = new Scanner(System.in);

        ArrayList<String> list = new ArrayList<>();

        for(int i=0;i<3;i++){
            System.out.println("Please Enter num");
            String strNum = sc.nextLine();
            list.add(strNum); // ["10", "2"]
        }

        int sum = 0;
        for (String val : list) { // "10" => "2"
            
            sum += Integer.parseInt(val); // unboxing = Object into premiti
        }

        System.out.println(sum);
    }
}
