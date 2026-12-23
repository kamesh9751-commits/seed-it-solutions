/**
 * Problem: Q0.148 - Descending Consecutive Sequence from Total Sum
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
      int a= sc.nextInt();
      int arr[]=new int[a];
      int ans=0;
      for(int i=0;i<a;i++){
        arr[i]=sc.nextInt();
        ans+=arr[i];
        
      }
      for(int i=0;i<a;i++){
        System.out.print((ans-arr[i])+" ");
      }
    }
}
