/*
 * Problem: X. Two intervals
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219158/problem/X
 * Language: Java 21
 */
import java.util.Scanner;

public class two_intervals {
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
      long l1 = sc.nextLong();
      long r1 = sc .nextLong();
      long l2 = sc.nextLong();
      long r2 = sc.nextLong();

      long left = Math.max(l1, l2);
      long right = Math.min(r1,r2);
      if (left <= right)
      {
          System.out.println( left +" "+ right);
      }else{
          System.out.println("-1");
      }

    }
}
