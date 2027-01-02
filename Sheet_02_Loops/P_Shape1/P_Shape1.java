/*
 * Problem: P. Shape1
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219432/problem/P
 * Language: Java 21
 */
import java.util.Scanner;

public class shape1 {
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int n = sc.nextInt();
       int i =0;
       for(i=1;i<=n;i++){

           for(int j = n;j>=i;j--){
               System.out.print("*");

           }
           System.out.println();
       }

    }
}
