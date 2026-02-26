import java.io.*;
import java.util.*;

public class practice {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner scanner = new Scanner (System.in);
        
        System.out.println("Enter the Breadth :");
        int Breath = scanner.nextInt();
        System.out.println("Enter the Height :");
        int Height =scanner.nextInt();
        if(Breath>0 && Height>0){
     int   Area = Breath *Height ;
     System.out.println(Area);
        }
        else{
            System.out.println("java.lang.Exception: Breadth and height must be positive");
        }
    }
}
