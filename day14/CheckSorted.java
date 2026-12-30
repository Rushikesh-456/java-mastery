import java.util.Scanner;
public class CheckSorted {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Size: ");
        int size =sc.nextInt();
        int[] arr = new int[size];
        System.out.println("Enter "+size+" Numbers:");
        for (int i = 0; i < arr.length; i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Entered Numbers:");
        for( int i =0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
        boolean isSorted = true;
        for (int i =0; i < arr.length-1; i++){
        if (arr[i] > arr [i+1]) {
            isSorted=false;
            break;
        }
        }
        if (isSorted) {
            System.out.println("Sorted");
        }    
         else {
            System.out.println("Not Sorted");
        }
            sc.close();
    }
    }