


import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author lamtr
 */
public class J01006_TinhSoFibonacci {
    static long[] f = new long[100];
    
    public static void fibo(){
        f[0] = 0;
        f[1] = 1;
        for(int i=2;i<93;i++) f[i] = f[i - 1] + f[i - 2];
    }

    public static void main(String[] args) {
        fibo();
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for(int ts=0;ts<t;ts++){
            int n = sc.nextInt();
            System.out.println(f[n]);
        }
    }
}
