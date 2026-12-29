/**
 * Problem: Q0.174 - Find Maximum Digit in a Number
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-29
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
      int n=sc.nextInt();
      int max=0;
      int digit;
      while(n>0)
        {
          digit=n%10;
          if(digit>max)
          {
            max=digit;
          }
          n=n/10;
        }
      System.out.println(max);
    }
}
