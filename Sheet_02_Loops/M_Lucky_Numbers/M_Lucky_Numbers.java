/*
 * Problem: M. Lucky Numbers
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219432/problem/M
 * Language: Java 21
 */
import java.util.Scanner;

public class lucky_number {
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int a = sc.nextInt();
       int b= sc.nextInt();
       boolean f = false;
       for(int i=a;i<=b;i++){
           int num= i;
           boolean lucky = true;
           while(num>0){
               int digit = num%10;
               if(digit != 4 && digit !=7){
                   lucky = false;
                   break;
               }
               num= num/10;
           }
           if (lucky){
               System.out.print(i + " ");
               f = true;
           }
       }if(!f){
           System.out.println("-1");
       }


    }
}
