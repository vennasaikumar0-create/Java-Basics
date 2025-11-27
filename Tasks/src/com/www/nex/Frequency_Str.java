package com.www.nex;
import java.util.Scanner;
public class Frequency_Str {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the String: ");
        String s = sc.next();        
        char[] ch = s.toCharArray();
        for (int i = 0; i < ch.length; i++) {
            int count = 1;
            if (ch[i] == '0') // if already counted skip
                continue;
            for (int j = i + 1; j < ch.length; j++) {
                if (ch[i] == ch[j]) {
                    count++;
                    ch[j] = '0'; // mark as counted
                }
            }
            System.out.print(ch[i] + " " + count+" ");
        }
        sc.close();
    }
}
