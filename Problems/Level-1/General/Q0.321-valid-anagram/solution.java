/**
 * Problem: Q0.321 - Valid Anagram
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-30
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
      String s=sc.next();
      String t=sc.next();
      StringBuilder sb=new StringBuilder(t);
      for(int i=0;i<s.length();i++){
        int j=sb.indexOf(""+s.charAt(i));
        if(j==-1){
          System.out.println("false");
          return;
        }
       sb.deleteCharAt(j);
      }
      System.out.println(sb.length()==0);
    }
}
