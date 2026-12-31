/*
 * Problem: W. Mathematical Expression
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219158/problem/W
 * Language: Java 21
 */
import java.util.Scanner;

public class expression {
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       long a = sc.nextLong();
       char op = sc.next().charAt(0);
       long b = sc.nextLong();
       char equal = sc.next().charAt(0);
       long c = sc.nextLong();

       if (op =='+')
       {
           long result = a + b ;
           if (result == c){
               System.out.println("Yes");
           }else {
               System.out.println(result);
           }

       }else if (op == '-')
       {
           long result = a - b ;
           if (result == c)
           {
               System.out.println("Yes");
           }else{
               System.out.println(result);
           }
       }else if ( op == '*')
       {
           long result = a * b ;
           if (result == c)
           {
               System.out.println("Yes");
           }else{
               System.out.println(result);
           }
       }
   }

}
