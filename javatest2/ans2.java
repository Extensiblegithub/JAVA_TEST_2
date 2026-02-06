package com.lpu.javatest2;

import java.util.Scanner;

public class ans2 {
    public static void manipulateString(int n, String str) {
        StringBuilder repeated = new StringBuilder();
        for (int i = 0; i < n; i++) {
            repeated.append(str);
        }
        String finalString = repeated.toString().toUpperCase();
        System.out.println(finalString);
        System.out.println("Length: " + finalString.length());
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String str = sc.next();
        manipulateString(n, str);
        sc.close();
    }
}
