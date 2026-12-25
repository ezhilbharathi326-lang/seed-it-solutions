/**
 * Problem: Q0.183 - Swap Halves of Phone Number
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
      if(n.length()==12)
      {
        n=n.substring(2);
      }
      int mid=n.length()/2;
      String first= n.substring(0,mid);
      String second=n.substring(mid);
      System.out.println(second+first);
    }
}
