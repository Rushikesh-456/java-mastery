import java.util.Scanner;
public class CountOccurrences {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Size: ");
        int size = sc.nextInt();
        int[] arr =new int[size];
        System.out.println("Enter "+ size +" Numbers: ");
        for (int i = 0; i < arr.length; i++) {
            arr[i]=sc.nextInt();
        }
        System.out.println("Entered Numbers: ");
        for (int i = 0; i < arr.length; i++) {
        System.out.println(arr[i]);
        }
        System.out.println("Target");
        int target=sc.nextInt();
        int count = 0;
        for (int i = 0; i < arr.length; i++){
            if (arr[i]==target) {
                count=count+1;
            }
        }
         System.out.println("Count: "+(count));
        sc.close();
    }
}
