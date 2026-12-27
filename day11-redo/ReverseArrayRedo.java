import java.util.Scanner;
public class ReverseArrayRedo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Size: ");
        int size = sc.nextInt();
        int[] arr = new int[size];
        System.out.println("Enter Numbers: ");
        for (int i = 0; i < arr.length; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Entered Numbers: ");
        for (int i = 0; i < arr.length; i++){
            System.out.println(arr[i]);            
        }
        System.out.println("Reverse Numbers:");
        for (int num = arr.length-1; num >= 0; num--){
            System.out.println(arr[num]);            
        }
        sc.close();
    }    
}
    

