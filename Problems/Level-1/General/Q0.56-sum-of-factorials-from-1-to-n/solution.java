/**
 * Problem: Q0.56 - Sum of Factorials from 1 to N
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-19
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
  Scanner sc=new Scanner(System.in);
  
        int n=sc.nextInt();
        long fact=1;
        long sum=0;
      for(int i=1;i<=n;i++)
        {
        fact=fact*i;
        sum=sum+fact;
        }
        System.out.println(sum);
     }  
    
}
