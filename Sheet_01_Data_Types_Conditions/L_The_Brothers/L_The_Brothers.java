/*
 * Problem: L. The Brothers
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219158/problem/L
 * Language: Java 21
 */
import java.util.Scanner;
public class string {
   public static void main(String[] args)
   {
        Scanner sc = new Scanner(System.in);
        String f1 =  sc.next();
        String s1 = sc.next();

        String f2 = sc.next();
        String s2 =  sc.next();

        if (s1.equals(s2)) {
            System.out.println("ARE Brothers");
        }else{
            System.out.println("NOT");
        }

    }
}
