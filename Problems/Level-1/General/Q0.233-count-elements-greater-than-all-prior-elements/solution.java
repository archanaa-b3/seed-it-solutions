/**
 * Problem: Q0.233 - Count Elements Greater Than All Prior Elements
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
        int n=sc.nextInt();
      int count=1;
      int max=sc.nextInt();
      for(int i=1;i<n;i++){
        int num=sc.nextInt();
      if(num>max){
        count++;
       max=num;
      }
        }
      System.out.println(count);
    }
}
