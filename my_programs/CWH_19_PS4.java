package my_programs;
import java.util.Scanner;

public class CWH_19_PS4 {
    public static void main(String[] args) {
        
        // Question 1

        // int a = 10;
        // if(a=11){
        //     System.out.println("i am 11");
        // }
        // else{
        //     System.out.println("i am not 11");
        // }


        // Question 2
        // byte m1,m2,m3;
        // Scanner Sc = new Scanner(System.in);
        // System.out.println("enter your marks in physics");
        // m1 = Sc.nextByte();
        // System.out.println("enter your marks in chemistry");
        // m2 = Sc.nextByte();
        // System.out.println("enter your marks in mathematics");
        // m3 = Sc.nextByte();
        // float avg = (m1+m2+m3)/3.0f;
        // System.out.println("The overall percentage is :" + avg);
        // if (avg>=40 && m1>=33 && m2>=33 && m3>=33) {
        //     System.out.println("Congratulations! you have been promoted ");     
        // }
        // else{
        //     System.out.println("Sorry!, You have been not promoted,\n Please try again");
        //     Sc.close();
        // }
            

        // Question 3

        Scanner Sc = new Scanner(System.in);
        System.out.println("enter your income in lakhs per annum");
        float tax = 0;
        float income = Sc.nextFloat();
        if (income <= 2.5) {
            tax = tax + 0;
            }
            else if(income>2.5f && income <= 5.0f){
                tax = tax + 0.05f*(income-2.5f);
            }
            else if (income > 5.0f && income <= 10.f) {
                tax = tax + 0.05f*(income-2.5f);
                tax = tax + 0.2f*(income-5.0f);
            }
            else if(income>10.0f){
                tax = tax + 0.05f*(income-2.5f);
                tax = tax + 0.2f*(income-5.0f);
                tax = tax + 0.3f*(income-10.0f);
            }
            System.out.println("the total tax paid by lion is:" + tax);
            Sc.close();
        }
    }


        // Question 4
         
        // Scanner sc = new Scanner(System.in);
        // int day = sc.nextInt();
        // switch (day) {
        //     case 1-> System.out.println("Monday");
        //     case 2-> System.out.println("Tuesday");
        //     case 3-> System.out.println("Wednesday");
        //     case 4-> System.out.println("Thursday");
        //     case 5-> System.out.println("Friday");
        //     case 6-> System.out.println("Saturday");
        //     case 7-> System.out.println("Sundayday");
        // }
        // sc.close();


        // Question 5

        // Scanner sc = new Scanner(System.in);
        // System.out.print("Enter a year: ");
        // int year = sc.nextInt();

        // // Leap year condition
        // if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
        //     System.out.println(year + " is a Leap Year");
        // } else {
        //     System.out.println(year + " is NOT a Leap Year.");
        // }

        // sc.close();


        // Question 6

//         Scanner sc = new Scanner(System.in);
//         String website = sc.next();
//         if (website.endsWith(".org")) {
//             System.out.println("this is an organizational website");
//         }
//         else if (website.endsWith(".com")) {
//             System.out.println("this is an commercial website");           
//         }
//         else if (website.endsWith(".in")) {
//             System.out.println("this is an indian website");
//     }
//     sc.close();
    
// }
//     }