/*
 * Problem: U. Float or int
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219158/problem/U
 * Language: Java 21
 */
import java.util.Scanner;

public class floatorint {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double a = sc.nextDouble();

        int integerPart = (int) a;
        double decimalPart = a - integerPart;

        if (decimalPart == 0) {
            System.out.println("int " + integerPart);
        } else {
            System.out.println("float " + integerPart + " " + decimalPart);
        }
    }
}