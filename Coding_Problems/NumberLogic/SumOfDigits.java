package Coding_Problems.NumberLogic;

import java.util.*;

public class SumOfDigits {
    public static void main(String[] args) {
        System.out.println("Enter The Number");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        //

        // Time Complexity:O(log n) as each number gets reduced by 10;
        // Space Complexity:O(1) as only fixed variables are used

        // Digital root
        if (n == 0) {
            n = 0;
        }

        n = 1 + (n - 1) % 9;

        System.out.println("Final Single Digit Sum is : " + n);
    }

}
