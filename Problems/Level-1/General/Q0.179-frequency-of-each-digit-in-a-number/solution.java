/**
 * Problem: Q0.179 - Frequency of Each Digit in a Number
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
     String n=sc.nextLine();
     for (int i =0;i<=9;i++)
        {
       int Count=0;
       for (int j=0;j<n.length();j++)
            {
           if(n.charAt(j)==(char)('0' +i))
              {
            Count++;
              }
            }
      System.out.println(i+" : " + Count);
        }
    }
}
