import java.util.Scanner;
public class SecondLargest {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Size: ");
        int n = sc.nextInt();
        System.out.println("Enter Numbers: ");
        int[] arr = new int[n]; 
        for (int i = 0; i < n; i++){
            arr[i] = sc.nextInt();            
        }
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
        if (arr[i] > largest) {
        secondLargest = largest;
        largest = arr[i];
        } else if (arr[i] > secondLargest && arr[i] !=largest) {
            secondLargest = arr[i];
        }       
        }
        if (secondLargest == Integer.MIN_VALUE) {
            System.out.println("No second largest number found");
        } else {
            System.out.println("Second Largest Number is: "+ secondLargest);
        }
        sc.close();
    }
}
