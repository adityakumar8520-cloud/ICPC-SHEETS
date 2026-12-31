/*
 * Problem: Z. Hard Compare
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219158/problem/Z
 * Language: Java 21
 */
import java.util.Scanner;

public class hard_compare {
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       long a = sc.nextLong();
       long b = sc.nextLong();
       long c = sc.nextLong();
       long d = sc.nextLong();
       double x = b * Math.log(a);
       double y = d * Math.log(c);
       if (x>y){
           System.out.println("YES");
       }else{
           System.out.println("NO");
       }

    }
}
