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
      int a=sc.nextInt();
      int b=0;
      while (a>0)
        {
          int n=a%10;
          if(n>b){
            b=n;
          }
          a=a/10;
        }
      System.out.println(b);
    }
}
