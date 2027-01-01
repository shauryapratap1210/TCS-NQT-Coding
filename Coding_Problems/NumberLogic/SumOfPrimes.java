// program to check whether a number is the sum of two primes or not

package Coding_Problems.NumberLogic;

import java.util.*;

public class SumOfPrimes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number");
        int n = sc.nextInt();

        // Sieve of Eratosthenes
        boolean isPrime[] = new boolean[n + 1];
        Arrays.fill(isPrime, true);

        // 0 and 1 ko mark kro
        isPrime[0] = false;
        isPrime[1] = false;

        // Iterate kro
        for (int i = 1; i <= Math.sqrt(n); i++) {
            if (isPrime[i] == true) {
                // Multiples mark kro
                for (int j = i * i; j <= n; j += i) {
                    isPrime[j] = false;
                }
            }
        }

        // ab loop chalao
        boolean check = false;
        for (int i = 2; i <= n; i++) {
            if (isPrime[i] == true) {
                int pair = n - i;
                if (isPrime[pair] == true) {
                    check = true;
                }
            }
        }

        System.out.println("Is Number sum of prime numbers ? true or false? : " + check);

        // Time Complexity:O(N*loglogN)
        // Space Complexity:O(N) as boolean array is used

    }

}
