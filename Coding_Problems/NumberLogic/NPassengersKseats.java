// Problem Statement : There are n passengers and k seats in a bus. The passengers are to be seated in the seats such that no two passengers are adjacent. Find the number of ways to seat the passengers.

package Coding_Problems.NumberLogic;

import java.util.*;

public class NPassengersKseats {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Passengers in n and Seats in r : ");
        System.out.println("Enter Passengers : ");
        long n = sc.nextInt();
        System.out.println("Enter Seats: ");
        long r = sc.nextInt();
        /*
         * Brute Force :O(N)
         * long num=fact(n);
         * long den=fact(n-r);
         * return num/den;
         * 
         * long fact(int n){
         * long ans=1;
         * for(int i=1;i<=n;i++){
         * ans=ans*i;
         * return ans;
         * 
         * }
         * 
         * 
         * }
         */
        long ans = 1;
        long MOD = 1000000007;
        for (long i = n - r + 1; i <= n; i++) {
            ans = (ans * i) % MOD;

        }
        System.out.println("Number of ways = " + ans);

        // Time Complexity:O(r) where r is number of seats
        // Space Complexity:O(1) as only fixed variables are used
    }
}