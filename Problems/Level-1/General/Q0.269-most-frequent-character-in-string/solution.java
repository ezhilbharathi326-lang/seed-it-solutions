/**
 * Problem: Q0.269 - Most Frequent Character in String
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-24
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
      String s=sc.nextLine();
      char maxChar=' ';
      int maxCount=0;
      for(int i=0;i<s.length();i++)
        {
          char ch=s.charAt(i);
          if (ch==' ')
            continue;
          int count=0;
          for (int j =0;j<s.length();j++)
            {
              if(s.charAt(j)==ch)
            {
              count++;
            }
            }
          if ( count>maxCount)
          {
            maxCount=count;
            maxChar=ch;
          }
        }
      System.out.println(maxChar + ":"+ maxCount);
    } 
}
