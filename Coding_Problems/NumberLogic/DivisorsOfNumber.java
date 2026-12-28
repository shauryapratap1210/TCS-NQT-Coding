package Coding_Problems.NumberLogic;

//Find Divisors Of Number

import java.util.*;

public class DivisorsOfNumber {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number");
        int n = sc.nextInt();
        int arr[] = new int[1000];

        int count = 0;
        for (int i = 1; i <= n / i; i++) {
            if (n % i == 0) {
                arr[count++] = i;
                int pair = n / i;
                if (pair != i) {
                    arr[count++] = pair;
                }
            }
        }

        Arrays.sort(arr, 0, count);
        int arr1[] = Arrays.copyOf(arr, count);

        for (int i = 0; i < arr1.length; i++) {
            System.out.print(arr1[i] + " ");
        }

    }

}
// T.C:O(sqrt(n)+klogk) where sqrt(n for divisors AND klogk for sorting)
// S.C:O(k) where k is number of divisors
