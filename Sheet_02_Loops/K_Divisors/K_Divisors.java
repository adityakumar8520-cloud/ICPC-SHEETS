/*
 * Problem: K. Divisors
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219432/problem/K
 * Language: Java 21
 */
import java.util.Scanner;

public class divisors {
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int n = sc.nextInt();
       int i=1;
       for(i=1;i<=n;i++ ){
           if (n%i==0){
               System.out.println(i);
           }
       }


    }
}
