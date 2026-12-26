package Coding_Problems.NumberLogic;

import java.util.*;

public class GCD {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Numbers");
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        /*
         * int gcd = 1;
         * for (int i = 2; i <= Math.min(n1, n2); i++) {
         * if (n1 % i == 0 && n2 % i == 0) {
         * gcd = i;
         * }
         * }
         */
        // Time Complexity:O(min(n1,n2)) where n1 and n2 are the integers given as input
        // Space Complexity:O(1) as only constant variables are used

        while (n2 != 0) {
            int rem = n1 % n2;
            n1 = n2;
            n2 = rem;
        }

        System.out.println("Greatest Common Divisor is : " + n1);

        // Euclidean Algorithm T.C:O(log(min(n1,n2))) where n1 and n2 are Integers
        // S.C:O(1) : As only constant variables are used

    }

}
