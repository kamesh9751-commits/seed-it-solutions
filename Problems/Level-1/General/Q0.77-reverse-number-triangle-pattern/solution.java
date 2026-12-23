/**
 * Problem: Q0.77 - Reverse Number Triangle Pattern
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-23
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
      int a=sc.nextInt();
      for(int i=1;i<=a;i++){
        for(int j=i;j>=1;j--){
          System.out.print(j);
        }
        System.out.println();
      }
    }
}
