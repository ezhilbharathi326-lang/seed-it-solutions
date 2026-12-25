/**
 * Problem: Q0.181 - Check Palindrome Number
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
      String rev ="";
      for (int i=n.length()-1;i>=0;i--)
        {
          rev=rev+n.charAt(i);
        }
      if(n.equals(rev)){
        System.out.println("Yes");
      }
      else
      {
        System.out.println("No");
      }
        
    }
}
