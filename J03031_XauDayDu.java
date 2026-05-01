/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.util.Scanner;

/**
 *
 * @author lamtr
 */
public class J03031_XauDayDu {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine(); 
        while(t-- > 0) {
            String s = sc.nextLine().trim();
            int k = Integer.parseInt(sc.nextLine().trim());
            boolean[] pre = new boolean[26];
            for (char c : s.toCharArray()) {
                if (c >= 'a' && c <= 'z') pre[c - 'a'] = true;
            }
            int cnt = 0;
            for (boolean b : pre) {
                if (b) cnt++;
            }
            int miss = 26 - cnt;
            if (k >= miss) System.out.println("YES");
            else System.out.println("NO");
        }
    }
}
