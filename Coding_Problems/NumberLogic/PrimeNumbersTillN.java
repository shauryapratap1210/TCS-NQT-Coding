// Find all prime numbers from 1 to N using Sieve of Eratosthenes

package Coding_Problems.NumberLogic;

import java.util.*;

public class PrimeNumbersTillN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number");
        int n = sc.nextInt();
        ArrayList<Integer> ans = new ArrayList<>();

        // for (int i = 1; i <= n; i++) {
        // int count = 0;
        // for (int j = 1; j <= i / j; j++) {
        // if (i % j == 0) {
        // count++;
        // int pair = i / j;
        // if (pair != j) {
        // count++;
        // }
        // }
        // }

        // if (count == 2) {
        // ans.add(i);
        // }
        // }

        // Time Complexity:O(n*sqrt(n)) as n for outer loop and inner loop to calculate
        // number of divisors
        // Space Complexity:O(n) as ArrayList can contain upto n elements

        // Sieve of Eratosthenes
        boolean isPrime[] = new boolean[(n + 1)];
        Arrays.fill(isPrime, true);

        // 0 and 1 arent prime so mark them false
        isPrime[0] = false;
        isPrime[1] = false;

        // Iterate from 2 to Root(n) in order to mark not primes
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (isPrime[i] == true) {
                for (int j = 2; i * j <= n; j++) {
                    isPrime[j * i] = false; // ek prime number milne par uske multiples false mark
                }
            }
        }

        // Now Store all prime numbers in list
        for (int i = 2; i <= n; i++) {
            if (isPrime[i] == true) {
                ans.add(i);
            }
        }

        // Time Complexity :O(nlog logn) where n for iteration and log logn for
        // calculating prime numbers
        // Space Complexity:O(n ) number of elements can be upto n in ArrayList

        System.out.println(ans);

    }
}
