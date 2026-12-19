/**
 * Problem: Q0.46 - Classify Character Type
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
      char ch=sc.next().charAt(0);
      if(ch>='0'&&ch<='9'){
        System.out.println("NUMBER");
      }
      else if((ch>='a'&&ch<='z')||(ch>='A'&&ch<='Z')){
        System.out.println("ALPHABET");
      }
      else{
        System.out.println("SPECIAL CHARACTER ");
      }
    }
}
