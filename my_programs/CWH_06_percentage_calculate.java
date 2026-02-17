package my_programs;
import java.util.Scanner;

public class CWH_06_percentage_calculate  {
    public static void main(String[] args) {
//        float total = 500;
        System.out.println("taking input from the user");
        Scanner sc = new Scanner(System.in);
        System.out.println("enter first subject marks");
        float marks = sc.nextFloat();
        System.out.println("enter second subject marks");
        float marks2 = sc.nextFloat();
        System.out.println("enter third subject marks");
        float marks3 = sc.nextFloat();
        System.out.println("enter fourth subject marks");
        float marks4 = sc.nextFloat();
        System.out.println("enter fifth subject marks");
        float marks5 = sc.nextFloat();
        float Sum = marks + marks2 + marks3 + marks4 + marks5;
        System.out.println("The sum is: " + Sum);
        float percentage = Sum / 5;
        System.out.println("The percentage is: " + percentage);
        sc.close();


    }
}
