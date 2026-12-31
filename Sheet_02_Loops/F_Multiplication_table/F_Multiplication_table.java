/*
 * Problem: F. Multiplication table
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219432/problem/F
 * Language: Java 21
 */
import java.util.Scanner;

public class table {
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int n = sc.nextInt();
       int i =1;
       for( i=1;i<=12;i++){
           System.out.println(n + " * "+  i +" = "+ n*i);
       }

    }
}
