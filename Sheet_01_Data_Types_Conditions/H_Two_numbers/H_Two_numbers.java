/*
 * Problem: H. Two numbers
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219158/problem/H
 * Language: Java 21
 */
import java.util.Scanner;

public class twonumbers {
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       long m = sc.nextLong();
       long n = sc.nextLong();
       double sum =(double) m/n;
       System.out.println("floor " + (long)m + " / "+ (long)n + " = " + (long)Math.floor(sum));
       System.out.println("ceil " + (long)m + " / "+ (long)n + " = " + (long)Math.ceil(sum));
       System.out.println("round " + (long)m + " / "+ (long)n + " = " + (long)Math.round(sum));


    }
}
