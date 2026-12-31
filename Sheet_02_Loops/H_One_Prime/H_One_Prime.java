/*
 * Problem: H. One Prime
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219432/problem/H
 * Language: Java 21
 */
import java.util.Scanner;

public class prime {
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int n = sc.nextInt();
       boolean isprime = true;
       if(n<=1){
           isprime=false;
       }
        for(int i=2;i<n;i++){
            if (n%i== 0){
                isprime=false;
                break;
            }

        }if(isprime){
           System.out.println("YES");
       }else{
           System.out.println("NO");
       }
    }
}
