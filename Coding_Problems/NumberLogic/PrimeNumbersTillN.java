package Coding_Problems.NumberLogic;

import java.util.*;

public class PrimeNumbersTillN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number");
        int n = sc.nextInt();
        ArrayList<Integer> ans = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            int count = 0;
            for (int j = 1; j <= i / j; j++) {
                if (i % j == 0) {
                    count++;
                    int pair = i / j;
                    if (pair != j) {
                        count++;
                    }
                }
            }

            if (count == 2) {
                ans.add(i);
            }
        }

        System.out.println(ans);

        // Time Complexity:O(n*sqrt(n)) as n for outer loop and inner loop to calculate
        // number of divisors
        // Space Complexity:O(n) as ArrayList can contain upto n elements

    }
}
