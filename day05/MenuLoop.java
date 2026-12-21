import java.util.Scanner;
public class MenuLoop {
    public static void main(String[] args){
        Scanner sc=new Scanner (System.in);
        int choice;
        do{
        System.out.println("1.Welome");
        System.out.println("2.Lets Find Square Of Number");
        System.out.println("0.Exit");
        System.out.println("Please select any number between 0 to 2 of the Menu");         
        choice = sc.nextInt();
        if (choice==1) {
            System.out.println("WELCOME");
        }
       else if (choice==2) {
        System.out.println("Enter a number: ");
       int num = sc.nextInt();
       System.out.println("Square: " + (num*num));
    }
       else if (choice == 0) {
        System.out.println("Byee!");
        } else {
        System.out.println("Invalid choice, try again");        
       } 
        }while (choice !=0);   
        sc.close();
    }
}
