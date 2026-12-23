// // Given a positive integer N, determine whether it is a Strong Number or not.

// A number is considered a Strong Number if the sum of the factorial of its digits is equal to the number itself.

// Return "Yes" if the number is a Strong Number, else return "No".

package Coding_Problems.NumberLogic;

import java.util.*;

public class StrongNumber {

    public static int fact(int n) {
        int product = 1;
        while (n > 0) {
            product = product * n;
            n--;
        }

        return product;
    }

    public static void main(String[] args) {
        System.out.println("Enter Number");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;
        int temp = n;
        while (temp > 0) {
            int last_digit = temp % 10;
            sum = sum + fact(last_digit);
            temp /= 10;

        }

        if (sum == n) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
    }
}

// Time Complexity:where d is the number of digits=> in O(d) Spac
// Space Complexity: as constant number of variables is used