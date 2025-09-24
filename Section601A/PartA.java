package Section601A;

import java.util.ArrayList;
import java.util.Scanner;

public class PartA {
    
    public static void main(String[] args) {
        

        Scanner sc = new Scanner(System.in);
        ArrayList<String> list = new ArrayList<>();

        for(int i=0;i<3;i++){
            String strNum = sc.nextLine();
            list.add(strNum);
        }
int sum = 0;

        for (String ele : list) {
            
            sum += Integer.parseInt(ele); // Unboxing
        }
        System.out.println(sum);
    }
}
