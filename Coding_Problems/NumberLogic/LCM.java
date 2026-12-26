package Coding_Problems.NumberLogic;

/* Find the Least Common Multiple (LCM) of two numbers*/

import java.util.*;

public class LCM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Numbers");
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        int temp = n2;
        int gcd = n1;

        while (temp != 0) {
            int rem = gcd % temp;
            gcd = temp;
            temp = rem;
        }

        int lcm = (n1 / gcd) * n2;

        System.out.println("LCM of two numbers is : " + lcm);
    }

    // T.C:O(log(min(n1,n2))) where n1 and n2 are numbers
    // S.C:O(1) which means only fixed variables are used

}
