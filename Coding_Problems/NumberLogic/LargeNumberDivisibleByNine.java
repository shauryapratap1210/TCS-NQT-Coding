package Coding_Problems.NumberLogic;

import java.util.*;

// 
// 889. Check if a Large Number is Divisible by 9
// You are given a string s representing a large non-negative integer, return true if it is divisible by 9, otherwise return false.

// Due to the large size of the number, you cannot store it in standard numeric data types like int, long, or long long. You must process it as a string.

// A number is divisible by 9 if and only if the sum of its digits is divisible by 9.

public class LargeNumberDivisibleByNine {
    public static void main(String[] args) {
        System.out.println("Enter String");
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int sum = 0;
        for (int i = 0; i < s.length(); i++) {
            char a = s.charAt(i);
            sum += Character.getNumericValue(a);
        }

        if (sum % 9 == 0) {
            System.out.println("Divisible By 9");
        } else {
            System.out.println("Number isnt divisible by 9");
        }

        // Time Complexity:O(n) where n is number of characters in String
        // O(1): as only fixed variables are used

        // Optimized approach sum=sum+(s.charAt(i)-'0');

    }
}