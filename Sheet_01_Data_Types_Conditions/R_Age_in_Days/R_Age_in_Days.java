/*
 * Problem: R. Age in Days
 * Sheet: ICPC Assiut University Community
 * Link: https://codeforces.com/group/MWSDmqGsZm/contest/219158/problem/R
 * Language: Java 21
 */
import java.util.Scanner;

public class age {
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int days = sc.nextInt();
       int year = days/365;
       days = days%365;
       int month = days/30;
       days = days%30;

       System.out.println(year + " years");
       System.out.println(month + " months");
       System.out.println(days + " days");

    }
}
