/**
 * Problem: Q0.227 - Reverse Second Half of Array
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-31
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
      int n=sc.nextInt();
      int a[]=new int[n];
      for(int i=0;i<n;i++)
        {
          a[i]=sc.nextInt();
        }
      int start=n/2;
      int end=n-1;
      while (start<end)
        {
          int temp=a[start];
          a[start]=a[end];
          a[end]=temp;
          start++;
          end--;
        }
      for(int i=0;i<n;i++)
        {
          System.out.print(a[i]+" ");
        }
    }
}
