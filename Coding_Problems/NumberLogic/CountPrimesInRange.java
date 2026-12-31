// 268. Count primes in range L to R
// You are given an 2D array queries of dimension n*2.

// The queries[i] represents a range from queries[i][0] to queries[i][1] (include the end points).

// Return the count of prime numbers present in between each range in queries array.
package Coding_Problems.NumberLogic;

import java.util.*;

public class CountPrimesInRange {

    public ArrayList<Integer> primesInRange(ArrayList<int[]> queries) {

        ArrayList<Integer> ans = new ArrayList<>();

        if (queries == null || queries.isEmpty()) {
            return ans;
        }

        // Find maximum endpoint
        int n = 0;

        for (int[] q : queries) {
            n = Math.max(n, q[1]);
        }

        // Sieve of Eratosthenes
        boolean[] isPrime = new boolean[n + 1];

        Arrays.fill(isPrime, true);

        // Mark 0 and 1 as false
        isPrime[0] = false;

        if (n >= 1) {
            isPrime[1] = false;
        }

        // Mark multiples as non-prime
        for (int i = 2; i <= Math.sqrt(n); i++) {

            if (isPrime[i]) {

                for (int j = i * i; j <= n; j += i) {
                    isPrime[j] = false;
                }
            }
        }

        // // Process each query
        // for (int[] q : queries) {

        // int start = q[0];
        // int end = q[1];

        // int count = 0;

        // for (int i = start; i <= end; i++) {

        // if (isPrime[i]) {
        // count++;
        // }
        // }

        // ans.add(count);

        // Prefix sum
        int prefix[] = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            prefix[i] = prefix[i - 1];
            if (isPrime[i]) {
                prefix[i]++;
            }
        }

        // Answer each query
        for (int q[] : queries) {
            int start = q[0];
            int end = q[1];
            int count = prefix[end] - prefix[start - 1];

            ans.add(count);

            // Optimized T.C:O(Nlog logN+M)
            // S.C:O(N+M)

        }

        return ans;

        // T.C:O(Nlog logN )
        // S.C:O(N)
    }

    // Main method
    public static void main(String[] args) {

        CountPrimesInRange obj = new CountPrimesInRange();

        ArrayList<int[]> queries = new ArrayList<>();

        queries.add(new int[] { 2, 10 });
        queries.add(new int[] { 10, 20 });
        queries.add(new int[] { 1, 10 });
        // queries.add(new int[] { 0, 1 });

        ArrayList<Integer> result = obj.primesInRange(queries);

        System.out.println(result);
    }
}