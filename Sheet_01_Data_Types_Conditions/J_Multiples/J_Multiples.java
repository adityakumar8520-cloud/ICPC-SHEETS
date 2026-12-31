/*
 * Problem: J. Multiples
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219158/problem/J
 * Language: Java 21
 */
import java.util.Scanner;

public class multiples {
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       long a = sc.nextLong();
       long b = sc.nextLong();
       if (a%b==0||b%a==0){
           System.out.println("Multiples");
       }else{
           System.out.println("No Multiples");
       }

    }
}
