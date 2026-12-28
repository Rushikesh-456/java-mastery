import java.util.Scanner;
public class LinearSearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Size: ");
        int size =sc.nextInt();
        int[] arr = new int[size];
        System.out.println("Enter numbers: ");
        for (int i = 0; i < arr.length; i++)
        {
            arr[i] = sc.nextInt();            
        }
        System.out.println("Entered numbers are: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
        System.out.println("Enter number to search: ");
        int target = sc.nextInt();
        int index =-1;
        for(int i = 0; i<arr.length; i++){
            if (arr[i] == target) {
                index=i;
                break;
            }
        }
        if (index==-1) {
            System.out.println("Not Found");
        } else {
            System.out.println("Found at index: " + index);
        }
        sc.close();
    }
}
