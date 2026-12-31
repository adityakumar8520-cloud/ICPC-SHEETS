/*
 * Problem: E. Max
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219432/problem/E
 * Language: Java 21
 */
import java.util.Scanner;

public class max {
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int n = sc.nextInt();
       int max = sc.nextInt();
       for(int i= 1; i<n;i++){
           int x = sc.nextInt();
           if(x>max){
               max =x;
           }

       }
       System.out.println(max);
    }
}
