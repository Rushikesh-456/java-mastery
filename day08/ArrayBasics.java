import java.util.Scanner;
public class ArrayBasics {
public static void main(String[] args) {    
Scanner sc =new Scanner(System.in);
int[] nums = new int[5];
System.out.println("Enter 5 numbers:");
for (int i =0; i < nums.length; i++){
    nums[i] = sc.nextInt();
}
int sum = 0;
for (int x : nums) {
sum += x;  
}
System.out.println("sum:- " + (sum));
double avg = 0;
avg=(double)sum/nums.length;
System.out.println("Average is:- " + (avg));
int max = nums[0];
int min = nums[0];
for (int j : nums) {
    if (j>max) {
        max =j;
    }
    if (j<min) {
        min = j;
    }
    System.out.println("Max value is: " + (max));
    System.out.println("Min value is: " + (min));    
}
    sc.close();
}
}