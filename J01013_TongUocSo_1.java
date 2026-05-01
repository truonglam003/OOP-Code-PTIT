/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.util.Scanner;

/**
 *
 * @author lamtr
 */
public class J01013_TongUocSo_1 {
    static int[] prime = new int[2000005];
    
    static void sieve() {
        for (int i = 2; i <= 2000001; i++) {
            if (prime[i] == 0) {
                prime[i] = i;
                if ((long) i * i <= 2000001) {
                    for (int j = i * i; j <= 2000001; j += i) {
                        if (prime[j] == 0) prime[j] = i;
                    }
                }
            }
        }
    }
    
    // Tính tổng thừa số nguyên tố của n
    public static long tonguoc(int n) {
        long tong = 0;
        while (n > 1) {
            tong += prime[n];
            n /= prime[n];
        }
        return tong;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sieve();
        int t = sc.nextInt();
        long tong = 0;
        for (int i = 0; i < t; i++) {
            int n = sc.nextInt();
            tong += tonguoc(n);
        }
        System.out.println(tong);
    }
}
