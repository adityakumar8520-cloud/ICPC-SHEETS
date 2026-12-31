/*
 * Problem: N. Char
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219158/problem/N
 * Language: Java 21
 */
import java.util.Scanner;
 public class CAPITAL {
     public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         char X = sc.next().charAt(0);
         if(Character.isLowerCase(X))
         {
             System.out.println(Character.toUpperCase(X));
         }else{
             System.out.println(Character.toLowerCase(X));
         }

     }
}
