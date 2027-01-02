/*
 * Problem: O. Pyramid
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219432/problem/O
 * Language: Java 21
 */
import java.util.Scanner;

public class pyramid {
   public  static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int n = sc.nextInt();
       int i =0;
       for(i=1;i<=n;i++){

           for(int j = 1;j<=i;j++){
               System.out.print("*");

           }
           System.out.println();
       }


    }
}
