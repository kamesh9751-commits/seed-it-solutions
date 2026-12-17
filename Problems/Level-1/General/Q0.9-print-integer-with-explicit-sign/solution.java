/**
 * Problem: Q0.9 - Print Integer with Explicit Sign
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-17
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
      int n=sc.nextInt();
      if(n>=0){
        System.out.println("+"+n);
      }
      else {
        System.out.println(n);
      }
      sc.close();
    }
}
