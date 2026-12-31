/*
 * Problem: J. Primes from 1 to n
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219432/problem/J
 * Language: Java 21
 */
import java.util.Scanner;
 public class prime1t0n {
     public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         int n = sc.nextInt();
         for(int i= 2;i<=n;i++) {
             boolean prime = true;


             for (int j = 2; j < i; j++) {
                 if (i % j == 0) {
                     prime = false;
                     break;
                 }

             }

             if (prime) {
                 System.out.print(i + " ");
             }

         }

     }
 }