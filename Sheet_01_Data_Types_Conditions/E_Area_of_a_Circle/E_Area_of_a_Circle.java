/*
 * Problem: E. Area of a Circle
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219158/problem/E
 * Language: Java 21
 */
import java.util.Scanner;
public class area {
   public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double r = sc.nextDouble();
        double pi =  3.141592653;
        double area = pi*r*r;
        System.out.println(area);

    }
}
