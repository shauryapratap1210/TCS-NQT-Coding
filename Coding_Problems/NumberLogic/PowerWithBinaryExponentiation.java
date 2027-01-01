package Coding_Problems.NumberLogic;

import java.util.*;

public class PowerWithBinaryExponentiation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter value of x :");
        long x = sc.nextInt();
        System.out.println("Enter value of n : ");
        long n = sc.nextInt();

        long power = 1;
        int MOD = 1000000007;

        // x = x % MOD;

        // for (int i = 1; i <= n; i++) {
        // power = (power * x) % MOD;
        // }

        // Time Complexity:O(n) where n is exponential value
        // Space Complexity:O(1) as constant variables

        while (n > 0) {
            if (n % 2 == 1) {
                power = (power * x) % MOD;

            }
            x = (x * x) % MOD;
            n = n / 2;
        }

        // Optimized Approach
        // Time Complexity:O(log n)
        // Space Complexity:O(1)

        int result = (int) power;
        System.out.println("Exponential value of the following is : " + result);

    }

}