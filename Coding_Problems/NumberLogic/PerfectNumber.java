// WAP to check if number is perfect number.
// Perfect number is a positive integer that is equal to the sum of its proper positive divisors, that is, the sum of its positive divisors excluding the number itself.

package Coding_Problems.NumberLogic;

import java.util.Scanner;

public class PerfectNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number");
        int n = sc.nextInt();

        if (n < 1) {
            System.out.println("Not a perfect number");
        }

        int sum = 1;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                sum += i;
                int pair = n / i;
                if (pair != i) {
                    sum += pair;
                }
            }
        }

        if (sum == n) {
            System.out.println("Perfect Number");
        } else {
            System.out.println("Not a Perfect Number");
        }
    }
}

// Time Complexity:O(sqrt(n)): Checks upto root of n only
// Space Complexity:O(1): Constant Space
