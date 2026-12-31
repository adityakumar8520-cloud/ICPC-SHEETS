/*
 * Problem: V. Comparison
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219158/problem/V
 * Language: Java 21
 */

import java.util.Scanner;

public class comparison {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        long a = sc.nextLong();
        char op = sc.next().charAt(0);
        long b = sc.nextLong();

        if (op == '>') {
            if (a > b) {
                System.out.println("Right");
            } else {
                System.out.println("Wrong");
            }

        } else if (op == '<') {
            if (a < b) {
                System.out.println("Right");
            } else {
                System.out.println("Wrong");
            }

        } else if (op == '=') {
            if (a == b) {
                System.out.println("Right");
            } else {
                System.out.println("Wrong");
            }
        }
    }
}

