import java.util.Scanner;
public class CalculatorMenu {
public static void main(String[] args) {
    Scanner sc =new Scanner(System.in);
    int choice;
    do {
        System.out.println("1.Addition");
        System.out.println("2.Subtraction");
        System.out.println("0.Exit");
        choice =sc.nextInt();
        switch (choice) {
            case 1:
                System.out.println("Enter first number: ");
                int a1 =sc.nextInt();
                System.out.println("Enter second number: ");
                int b1 =sc.nextInt();
                System.out.println("Sum of both number: " + (a1+b1));
                break;
            case 2:
                System.out.println("Enter first number: ");
                int a2 =sc.nextInt();
                System.out.println("Enter second number: ");
                int b2 =sc.nextInt();
                System.out.println("Diff of number: " + (a2-b2));   
                break;     
                case 0:
                System.out.println("Byee!");
                break;
            default:
                    System.out.println("Invalid choice,try again");
                break;
        }
    } while (choice !=0);
    sc.close();
}    
}