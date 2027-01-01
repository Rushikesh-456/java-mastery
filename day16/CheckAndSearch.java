import java.util.Scanner;
public class CheckAndSearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Size: ");
        int size = sc.nextInt();
        int[] arr = new int[size];
        System.out.println("Enter "+size+" Numbers:");
        for (int i = 0; i < arr.length; i++){
            arr[i]=sc.nextInt();
        }
        boolean isSorted = true;
        for (int i = 0; i < arr.length-1; i++){
            if (arr[i]> arr[i+1]) {
                isSorted = false;
                break;                
            }
        }
        int low = 0;
        if (isSorted) {
        int high = arr.length-1;
        int index = -1;
        System.out.println("Number to search: ");
        int target = sc.nextInt();
        while (low <= high) {
            int mid = (low + high)/2;
            if (arr[mid] == target) {
                index = mid;
                break;
            } else if (target > arr[mid]) {
                low = mid + 1;
            } else {
                high = mid-1;
            }
        }            
            if (index == -1) {
                System.out.println("Not Found");
            } else {
                System.out.println("Found at index: "+ index );
            }        
        } else{
            System.out.println("Array is not sorted. Cannot run Binary Search.");
        }
        sc.close();
    }
}