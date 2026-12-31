/*
 * Problem: T. Sort Numbers
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219158/problem/T
 * Language: Java 21
 */
import java.util.Scanner;

public class sorting {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long a = sc.nextLong();
        long b = sc.nextLong();
        long c = sc.nextLong();

        long x = a;
        long y = b;
        long z = c;

        if (x > y) {
            long temp = x;
            x = y;
            y = temp;
        }

        if (x > z) {
            long temp = x;
            x = z;
            z = temp;
        }

        if (y > z) {
            long temp = y;
            y = z;
            z = temp;
        }

        // Sorted elements
        System.out.println(x);
        System.out.println(y);
        System.out.println(z);

        System.out.println();

        // Original elements
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
    }
}
