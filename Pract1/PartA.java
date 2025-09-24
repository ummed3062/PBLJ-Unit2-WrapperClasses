package Pract1;

import java.util.ArrayList;
import java.util.Scanner;

public class PartA {
    
    public static void main(String[] args) {

        // int => Integer, float => Float


        int a = 0;
        Integer b = 10;
        
        
        
        ArrayList<String> list =  new ArrayList<>();

        Scanner sc = new Scanner(System.in);

        for(int i =0;i<3;i++){
            String strNum = sc.nextLine();
            list.add(strNum);
        }

        System.out.println(list);
        int sum  = 0;
        for (String valString : list) {
            sum += Integer.parseInt(valString);
        }
        System.out.println(sum);
    }
}
