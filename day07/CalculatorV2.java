import java.util.Scanner;
public class CalculatorV2 {
    public static void main(String[] args) {
    Scanner sc =new Scanner(System.in);
    int choice;
    do {
        System.out.println("1.Addition");
        System.out.println("2.Subtraction");
        System.out.println("3.Division");
        System.out.println("4.Multiplication");
        System.out.println("0.Exit");
        System.out.println("Enter choice: ");
        choice =sc.nextInt();
        switch (choice) {
            case 1:
            System.out.println("Enter first number: ");
            int a =sc.nextInt();
            System.out.println("Enter second number: ");
            int a1 =sc.nextInt();
            System.out.println("Addition of both number is: " + (a+a1));    
                break;
            case 2:
                System.out.println("Enter first number: ");
                int s =sc.nextInt();
                System.out.println("Enter second number: ");
                int s1 =sc.nextInt();
                System.out.println("Subtraction of both number is: " + (s-s1));
                break;
            case 3:
                System.out.println("Enter numerator number: ");
                double d =sc.nextDouble();
                System.out.println("Enter denominator number: ");
                double d1 =sc.nextDouble();
                if (d1 ==0) {
                    System.out.println("denominator cannot be zero");                    
                } else {     
                    System.out.println("Division of both number is: " + (d/d1));
                }
                break;       
            case 4:
                System.out.println("Enter first number: ");
                int m =sc.nextInt();
                System.out.println("Enter second number: ");
                int m1 =sc.nextInt();
                System.out.println("Multiplication of both number is: " + (m*m1));                
                break;
            case 0:
                System.out.println("Byeee!");
                break;    
            default:
                System.out.println("Invalid choice, try again");
                break;
            }
        }while (choice !=0);
        sc.close();
    }
    
}