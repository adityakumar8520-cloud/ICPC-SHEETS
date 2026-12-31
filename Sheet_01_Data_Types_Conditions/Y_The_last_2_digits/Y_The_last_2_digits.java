/*
 * Problem: Y. The last 2 digits
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219158/problem/Y
 * Language: Java 21
 */
import java.util.Scanner;

public class last_digits {
   public static void main(String[] args) {

       Scanner sc = new Scanner(System.in);
        long a = sc.nextLong();
        long b = sc.nextLong();
        long c = sc.nextLong();
        long d = sc.nextLong();
        long p = a%100;
        long q = b%100;
        long r = c%100;
        long s = d%100;
        long result = (p*q*r*s)%100;
        System.out.printf("%02d" , result);
    }
}
