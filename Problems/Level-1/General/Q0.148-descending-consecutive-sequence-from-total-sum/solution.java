/**
 * Problem: Q0.148 - Descending Consecutive Sequence from Total Sum
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-23
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
        int n =sc.nextInt();
        long[]a=new long[n];
        long sum =0;
        for (int i=0;i<n;i++)
        {
            a[i]=sc.nextLong();
            sum+= a[i];
        }
        for(int i=0;i<n;i++)
        {
            System.out.print((sum-a[i])+" ");
        }
        sc.close();
    }
}
