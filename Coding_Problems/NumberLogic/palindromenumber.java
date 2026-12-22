package Coding_Problems.NumberLogic;

import java.util.*;

/**
 * palindromenumber
 * Time Complexity:O(d) where d is number of digits
 * Space Complexity:as num reversed so space constant
 */
public class palindromenumber {

    public static void main(String[] args) {
        System.out.println("Enter Number");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int temp = num;
        int newNum = 0;

        while (temp > 0) {
            int last_digit = temp % 10;
            newNum = (newNum * 10) + last_digit;
            temp = temp / 10;
        }

        if (newNum == num) {
            System.out.println("Number is Palindrome");
        } else {
            System.out.println("Number is not Palindrome");
        }
    }
}
