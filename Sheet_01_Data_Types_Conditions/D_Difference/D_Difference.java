/*
 * Problem: D.  Difference
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219158/problem/D
 * Language: Java 21
 */
import java.util.Scanner;
public class difference {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long a = sc.nextLong();
        long b = sc.nextLong();
        long c = sc.nextLong();
        long d = sc.nextLong();
        long result = (a*b)-(c*d);
        System.out.println("Difference = "+ result);
    }
}
