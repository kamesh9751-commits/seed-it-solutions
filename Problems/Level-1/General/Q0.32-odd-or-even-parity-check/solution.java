/**
 * Problem: Q0.32 - Odd or Even Parity Check
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-19
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
      int a=sc.nextInt();
      if(a%2==0){
        System.out.println("Even");
      }
      else{
        System.out.println("Odd");
      }
    }
}
