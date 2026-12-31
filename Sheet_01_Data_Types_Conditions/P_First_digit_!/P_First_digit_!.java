/*
 * Problem: P. First digit !
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219158/problem/P
 * Language: Java 21
 */
import java.util.Scanner;

public class evenodd {
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int x = sc.nextInt();
       int firstdigit = x/1000;
       if (firstdigit%2==0){
           System.out.println("EVEN");
       }else{
           System.out.println("ODD");
       }

    }
}
