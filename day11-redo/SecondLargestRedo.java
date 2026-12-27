import java.util.Scanner;
public class SecondLargestRedo {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter Size: ");
    int size = sc.nextInt();
    int[] arr = new int[size];
    System.out.println("Enter "+ size +" Numbers");
    for (int i = 0; i < arr.length; i++){
        arr[i] = sc.nextInt();
    }
    System.out.println("Numbers Are: ");
    for (int i = 0; i < arr.length; i++){
        System.out.println(arr[i]);
    }
    int largest = Integer.MIN_VALUE;
    int secondlargest = Integer.MIN_VALUE;
    for (int i= 0; i < arr.length; i++) {
        if (arr[i]>largest) {
            secondlargest = largest;
            largest = arr[i];
        } else if (arr[i] != largest && arr[i] > secondlargest) {
            secondlargest = arr [i];
        }
    }
    System.out.println("Largest Number: " + (largest));
    if (secondlargest == Integer.MIN_VALUE) {
    System.out.println("No Second Largest Number");
    } else {
    System.out.println("Second Largest Number: " + (secondlargest));
    }
    sc.close();
}    
}