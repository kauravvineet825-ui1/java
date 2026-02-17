package my_programs;

import java.util.Scanner;
public class CWH_05_taking_input  {
    public static void main(String[] args) {
        System.out.println("taking input from the user");
        Scanner sc = new Scanner(System.in);
        System.out.println("enter first number");
       // int a = sc.nextInt();
        float a = sc.nextFloat();
        System.out.println("enter second number");
       // int b = sc.nextInt();
        float b = sc.nextFloat();
       // int Sum = a + b;
        float Sum2 = a + b;
        System.out.println("the Sum of these numbers is");
        System.out.println(Sum2);
        sc.close();
}
}
