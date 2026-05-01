/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.util.Scanner;

/**
 *
 * @author lamtr
 */
public class J01007_KiemTraSoFibonacci {
    public static boolean checkfibo(long n){
        if(n == 0 || n == 1) return true;
        long f, f1 = 1, f2 = 0;
        for(int i=2;i<93;i++){
            f = f1 + f2;
            if(n == f) return true;
            f2 = f1;
            f1 = f;
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for(int tc=0;tc<t;tc++){
            long n = sc.nextLong();
            if(checkfibo(n)) System.out.println("YES");
            else System.out.println("NO");
        }
    }
}
