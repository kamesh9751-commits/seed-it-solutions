/**
 * Problem: Q0.278 - Reverse Odd Length Words in Sentence
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-28
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
      String s=sc.nextLine();
      String words []=s.split(" ");
      for(int i=0;i<words.length;i++){
        if(words [i].length()%2!=0){
          for(int j=words [i]. length ()-1;j>=0;j--){
            System.out.print(words[i].charAt(j));
          }
          }
          else{
          System.out.print(words [i]);
          }
        System.out.print(" ");
        }
        
      
    }
}
