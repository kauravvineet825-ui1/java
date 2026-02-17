package my_programs;
import java.util.Scanner;
public class CWH_18_else_If {

    public static void main(String[] args) {
        int age;
        System.out.println("Enter your age!");
        Scanner sc = new Scanner(System.in);
        age = sc.nextInt();
        switch (age) {
            case 18:
                System.out.println("you are become an adult");
                break;
            case 23:
                System.out.println("you are going to job");
                break;
            case 60:
                System.out.println("you are going to retired");
                break;        
            default:
                System.out.println("enjoy your life!");
                break;
        }
        System.out.println("thanks for using my java code");
        sc.close();
    }
}
        // if(age>56){
        //     System.out.println("You are experienced");
        // }
        // else if(age>46){
        //     System.out.println("you are semi-Experienced");
        // }
        // else if(age>36){
        //     System.out.println("You are semi-semi-experienced");
        // }
        // else{
        //     System.out.println("you are not Experienced");
        // }
    