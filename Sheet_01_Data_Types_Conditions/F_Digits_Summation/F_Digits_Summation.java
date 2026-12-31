/*
 * Problem: F. Digits Summation
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219158/problem/F
 * Language: Java 21
 */
import java.util.Scanner;
public class summation {
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        long a = sc.nextLong();
        long b = sc.nextLong();
        long result = (a%10)+(b%10);
        System.out.print(result);

    }
}
