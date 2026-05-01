/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.util.Scanner;

/**
 *
 * @author lamtr
 */
public class J01009_TongGiaiThua {
    public static long gt(long n){
        if(n == 1) return 1;
        return n * gt(n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong(), tong = 0;
        for(int i = 1;i <= n;i++){
            tong += gt(i);
        }
        System.out.println(tong);
    }
}
