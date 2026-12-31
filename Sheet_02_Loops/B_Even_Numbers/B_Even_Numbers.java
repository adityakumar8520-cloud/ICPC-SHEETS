/*
 * Problem: B. Even Numbers
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219432/problem/B
 * Language: Java 21
 */
import java.util.Scanner;

public class evenno {
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       long n = sc.nextLong();
       for (long i=1;i<=n;i++){
           if(i%2==0) {
               System.out.println(i);
           }
       }if (n<2){
           System.out.println("-1");
       }


    }
}
