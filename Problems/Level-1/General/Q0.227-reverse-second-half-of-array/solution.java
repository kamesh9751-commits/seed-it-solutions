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
      int []arr=new int[n];
      for(int i=0;i<n;i++)
        arr[i]=sc.nextInt();
        int a=n/2;
          int r=n-1;
        while (a<r){
          int temp=arr[a];
          arr[a]=arr[r];
          arr[r]=temp;
          a++;
          r--;
        }
      
        for(int i=0;i<n;i++)
          System.out.print(arr[i]+" ");
      
    }
}
