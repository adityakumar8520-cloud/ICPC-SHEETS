/*
 * Problem: N. Numbers Histogram
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219432/problem/N
 * Language: Java 21
 */
import java.util.Scanner;

public class histogram {
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       char c = sc.next().charAt(0);
       int n = sc.nextInt();
       for(int i =1;i<=n;i++) {
           int x = sc.nextInt();

           for (int j = 1; j <=x; j++){
               System.out.print(c);
           }
           System.out.println();
       }
   }
}
