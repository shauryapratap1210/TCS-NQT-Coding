package Coding_Problems.NumberLogic;
// A number which is divisible by sum of its digits 

// O(d):d is number of digits
// Space Complexity:O(1) as fixed variables used
import java.util.*;

public class harshadNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number");
        int n = sc.nextInt();
        int temp = n;
        int sum = 0;
        while (temp > 0) {
            int digit = temp % 10;
            sum = sum + digit;
            temp /= 10;
        }
        if (n % sum == 0) {
            System.out.println("It is a harshad Number");
        } else {
            System.out.println("It is not a harshad Number");
        }
    }

}
