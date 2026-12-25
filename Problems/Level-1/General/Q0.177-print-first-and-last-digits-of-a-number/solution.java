/**
 * Problem: Q0.177 - Print First and Last Digits of a Number
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-25
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
      long n=sc.nextLong();
      long last =n%10;
      while (n>=10)
        {
          n=n/10;
        }
      long first=n;
      System.out.println(first+" "+last);
    }
}
