/**
 * Problem: Q0.59 - Check Power of Two
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-19
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
      int n=sc.nextInt();
      if (n>0&&(n&(n-1))==0) 
      {
        System.out.println("YES");
      }
      else
      {
        System.out.println("NO");
      }
    }
}
