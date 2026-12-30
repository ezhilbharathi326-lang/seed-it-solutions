/**
 * Problem: Q0.321 - Valid Anagram
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-30
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
      String s=sc.nextLine();
      String t=sc.nextLine();
      int count=0;
      if(s.length()!=t.length())
      {
       System.out.println("false");
     }
      else
      {
        for (int i=0;i<s.length();i++)
          {
            for (int j=0;j<t.length();j++)
              { 
                if(s.charAt(i)==t.charAt(j))
                { count++;
                  t=t.substring(0,j)+t.substring(j+1);
                  break;
                }
              }
          }
        if(count==s.length())
        {
         System.out.println("true");
        }
        else
        {
          System.out.println("false");
        }
      }
    }
}
