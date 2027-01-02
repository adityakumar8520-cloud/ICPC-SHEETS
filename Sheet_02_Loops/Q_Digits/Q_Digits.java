/*
 * Problem: Q. Digits
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219432/problem/Q
 * Language: Java 21
 */

    import java.util.Scanner;

    public class digitt {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            long n = sc.nextLong();
            long rem;
            for (int i = 0; i < n; i++) {
                long x = sc.nextLong();
                do {
                    rem = x % 10;
                    System.out.print(rem + " ");
                    x = x / 10;

                } while (x > 0);
                System.out.println("");
            }
        }
    }
