/**
 * Problem: Q0.29 - Sort Three Integers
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
        int a=sc.nextInt();
      int b=sc.nextInt();
      int c=sc.nextInt();
      int t;
      if(a>b){t=a;a=b;b=t;}
      if(a>c){t=a;a=c;c=t;}
      if(b>c){t=b;b=c;c=t;}
      System.out.println(a+" "+b+" "+c);
  
      
    }
}
