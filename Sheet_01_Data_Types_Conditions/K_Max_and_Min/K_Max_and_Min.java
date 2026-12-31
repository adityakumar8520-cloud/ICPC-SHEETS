/*
 * Problem: K. Max and Min
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219158/problem/K
 * Language: Java 21
 */
import java.util.Scanner;

public class max {
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       long a = sc.nextLong();
       long b = sc.nextLong();
       long c = sc.nextLong();
       long min = Math.min(a,Math.min(b,c));
       long max = Math.max(a,Math.max(b,c));
       System.out.println(min + " " + max);

    }
}
