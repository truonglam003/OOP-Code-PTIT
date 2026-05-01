/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.util.Scanner;

/**
 *
 * @author lamtr
 */
public class J01018_SoKhongLienKe {
    public static boolean check(Long n){
        long trc = n % 10, sau;
        n /= 10;
        while(n > 0){
            sau = n % 10;
            if(Math.abs(trc - sau) != 2) return false;
            n /= 10;
            trc = sau;
        }
        return true;
    }
    
    public static long tongcs(long n){
        long tong = 0;
        while(n > 0){
            tong += n % 10;
            n /= 10;
        }
        return tong;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for(int tc = 0;tc < t;tc++){
            long n = sc.nextLong();
            if(check(n) && tongcs(n) % 10 == 0) System.out.println("YES");
            else System.out.println("NO");
        }
    }
}
