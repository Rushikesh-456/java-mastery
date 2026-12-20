import java.util.Scanner;
public class UserCountdown {
        public static void main(String[] args) {
          Scanner sc = new Scanner(System.in);
          System.out.print("Enter start number: ");
         int n = sc.nextInt();
            while (n >=1) {
            System.out.println(n);        
            n--;
            }
            System.out.println("GO!!");
            sc.close();
        } 
}
