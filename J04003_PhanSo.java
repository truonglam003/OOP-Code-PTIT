/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.util.Scanner;

/**
 *
 * @author lamtr
 */
class PhanSo{
    private long tu, mau;
    
    public PhanSo(long tu, long mau){
        this.tu = tu;
        this.mau = mau;
    }
    
    public long getTu(){
        return tu;
    }
    
    public long getMau(){
        return mau;
    }
    
    public static long gcd(long a, long b){
        if(b == 0) return a;
        return gcd(b, a % b);
    }
}

public class J04003_PhanSo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long x = sc.nextLong(),
             y = sc.nextLong();
        PhanSo chill = new PhanSo(x, y);
        long uoc = PhanSo.gcd(chill.getTu(), chill.getMau());
        System.out.printf("%d/%d", chill.getTu() / uoc, chill.getMau() / uoc);
    }
}
