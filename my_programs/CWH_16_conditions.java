package my_programs;
import java.util.Scanner;

public class CWH_16_conditions {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your age");
        int age = sc.nextInt();
        if (age > 18) {
            System.out.println("You can drive!");
        }
        else{
            System.out.println("You can't drive yet!");
            sc.close();
        }
    }
}
