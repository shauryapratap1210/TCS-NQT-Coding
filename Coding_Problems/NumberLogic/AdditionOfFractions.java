// Problem : Add two fractions
// Example : 1/2 + 1/3 = 5/6

package Coding_Problems.NumberLogic;

import java.util.*;

public class AdditionOfFractions {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String frac1 = sc.nextLine();
        String frac2 = sc.nextLine();

        // Extract Numerator and Denominator
        String s1[] = frac1.split("/");
        String s2[] = frac2.split("/");

        // Convert to Int
        int num1 = Integer.parseInt(s1[0]);
        int den1 = Integer.parseInt(s1[1]);
        int num2 = Integer.parseInt(s2[0]);
        int den2 = Integer.parseInt(s2[1]);

        int num = 0;
        int den = 0;
        int divisor;

        // Check Numerator
        if (den1 == den2) {
            num = num1 + num2;
            den = den1;
        } else {
            num = (num1 * den2) + (num2 * den1);
            den = den1 * den2;
        }

        // Calculate GCD
        int p = num;
        int q = den;
        while (q != 0) {
            int rem = p % q;
            p = q;
            q = rem;
        }

        divisor = p;

        num = num / divisor;
        den = den / divisor;

        System.out.println("Sum is : " + num + "/" + den);

    }
}

// Time Complexity:O(log(min(num,den)))
// Space Complexity:O(1) :Excluding input parsing