/*
 * Problem: L. GCD
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219432/problem/L
 * Language: Java 21
 */
import java.util.Scanner;

public class gcd {
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int a = sc.nextInt();
       int b = sc.nextInt();
       int i = 1;
       int gcd = 0;
       for (i = 1; i <= a && i <= b; i++) {
           if (a % i == 0 && b % i == 0) {
               gcd = i;
           }

       }
       System.out.print(gcd);


   }
}
