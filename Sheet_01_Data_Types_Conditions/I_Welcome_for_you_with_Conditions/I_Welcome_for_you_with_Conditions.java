/*
 * Problem: I. Welcome for you with Conditions
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219158/problem/I
 * Language: Java 21
 */
import java.util.Scanner;

public class welcome {
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int a = sc.nextInt();
       int b = sc.nextInt();
       if (a>b||a==b){
           System.out.println("Yes");
       }else{
           System.out.println("No");
       }

    }
}
