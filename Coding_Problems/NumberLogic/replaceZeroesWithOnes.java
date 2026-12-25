// You are given an integer N. Your task is to return the integer formed by replacing every digit 0 with 1 in the decimal representation of N.
// Time Complexity:O(d) where d is number of digits as each digit is traversed once
// Space Complexity:O(d) because we are using String and StringBuilder both

package Coding_Problems.NumberLogic;

import java.util.*;

public class replaceZeroesWithOnes {
    public static void main(String[] args) {
        System.out.println("Enter the number");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        // String s = String.valueOf(n);
        // StringBuilder sb = new StringBuilder();
        // for (int i = 0; i < s.length(); i++) {
        // if (s.charAt(i) == '0') {
        // sb.append('1');
        // } else {
        // sb.append(s.charAt(i));
        // }
        // }

        // n = Integer.parseInt(sb.toString());
        int result = 0;
        if (n == 0) {
            result = 1;
        }

        int place = 1;
        while (n > 0) {
            int digit = n % 10;
            if (digit == 0) {
                digit = 1;
            }

            result = result + digit * place;
            place = place * 10;
            n /= 10;

        }
        System.out.println("The Updated Number is " + result);

        // Time Complexity:O(d) where d is number of digits
        // Space Complexity:O(1) where only fixed variables are used

    }
}
