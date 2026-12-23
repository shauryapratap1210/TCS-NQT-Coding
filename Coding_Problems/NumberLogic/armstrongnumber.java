package Coding_Problems.NumberLogic;

import java.util.*;

// Armstrong Number
// Time Complexity:O(d) where d is number of digits
// Space Complexity:O(1) as variables used are constant

public class armstrongnumber {
    public static void main(String args[]) {
        System.out.println("Enter Number");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int temp = num;
        int digits = String.valueOf(num).length();
        int sum = 0;
        while (temp > 0) {
            int last_digit = temp % 10;
            sum = sum + (int) Math.pow(last_digit, digits);
            temp /= 10;
        }

        if (sum == num) {
            System.out.println("Number is Armstrong");
        } else {
            System.out.println("Number is not Armstrong");
        }

    }

}
