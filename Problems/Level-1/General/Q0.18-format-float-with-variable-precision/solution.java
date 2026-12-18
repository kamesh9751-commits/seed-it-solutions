/**
 * Problem: Q0.18 - Format Float with Variable Precision
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-18
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
      float k=sc.nextFloat();
      int s=sc.nextInt();
      System.out.printf("%."+s+"f",k);
      sc.close();
    }
}
