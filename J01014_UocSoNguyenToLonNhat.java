/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.util.Scanner;

/**
 *
 * @author lamtr
 */
public class J01014_UocSoNguyenToLonNhat {
    public static long uoc(long n){
        long max_u = 0;
        while (n % 2 == 0) {
            max_u = 2;
            n /= 2;
        }
        for (long i = 3; i * i <= n; i += 2) {
            while (n % i == 0) {
                max_u = i;
                n /= i;
            }
        }
        if (n > 1) max_u = n;
        return max_u;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for(int tc = 0;tc < t;tc++){
            long n = sc.nextLong();
            System.out.println(uoc(n));
        }
    }
}
