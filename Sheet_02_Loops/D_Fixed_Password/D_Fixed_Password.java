/*
 * Problem: D. Fixed Password
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219432/problem/D
 * Language: Java 21
 */
import java.util.Scanner;

public class password {
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       //int x= 0;
       for(int i = 1; i<9999; i++){
           int n = sc.nextInt();
           if (n==1999){
               System.out.println("Correct");
               break;
           }else{
               System.out.println("Wrong");
           }
       }

    }
}
