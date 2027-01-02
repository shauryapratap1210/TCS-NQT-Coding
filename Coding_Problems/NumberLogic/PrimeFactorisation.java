// Prime Factorisation of a Numbers

package Coding_Problems.NumberLogic;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PrimeFactorisation {

    public List<List<Integer>> primeFactors(int[] queries) {
        // your code goes here

        // Calculate Max
        int maxVal = 0;
        for (int q : queries) {
            maxVal = Math.max(q, maxVal);
        }

        // Sieve
        boolean isPrime[] = new boolean[maxVal + 1];
        int spf[] = new int[maxVal + 1];

        Arrays.fill(isPrime, true);
        isPrime[0] = false;
        isPrime[1] = false;

        for (int i = 0; i <= maxVal; i++) {
            spf[i] = i;
        }

        for (int i = 2; i <= Math.sqrt(maxVal); i++) {

            if (isPrime[i] == true) {
                for (int j = i * i; j <= maxVal; j += i) {
                    isPrime[j] = false;
                    if (spf[j] == j) {
                        spf[j] = i;
                    }
                }
            }
        }

        List<List<Integer>> result = new ArrayList<>();
        for (int x : queries) {
            result.add(getfactors(x, spf));
        }

        return result;

        // Time Complexity:O(Nlog logN)+O(QlogN) where Q is length of Queries and
        // N=maxVal
        // Space Complexity:O(N+QlogN)

    }

    private List<Integer> getfactors(int x, int spf[]) {
        List<Integer> factors = new ArrayList<>();
        while (x > 1) {
            int p = spf[x];
            factors.add(p);
            x /= p;
        }

        return factors;
    }

    public static void main(String[] args) {
        int queries[] = { 2, 3, 4, 5, 6 };
        List<List<Integer>> result = new PrimeFactorisation().primeFactors(queries);
        System.out.println(result);

    }
}
