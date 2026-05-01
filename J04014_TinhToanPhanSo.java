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

    public PhanSo(long tu, long mau) {
        this.tu = tu;
        this.mau = mau;
    }

    public long getTu() {
        return tu;
    }

    public long getMau() {
        return mau;
    }
    
    public static long gcd(long a, long b) {
        if (b == 0) return a;
        return gcd(b, a % b);
    }

    public static long lcm(long a, long b) {
        return a / gcd(a, b) * b;
    }

    public void rutgon() {
        long g = gcd(tu, mau);
        tu /= g;
        mau /= g;
    }

    public PhanSo tongps(PhanSo other) {
        long mauchung = lcm(this.mau, other.mau);
        long tu1 = this.tu * (mauchung / this.mau);
        long tu2 = other.tu * (mauchung / other.mau);
        PhanSo res = new PhanSo(tu1 + tu2, mauchung);
        res.rutgon();
        return res;
    }
}

public class J04014_TinhToanPhanSo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            long x = sc.nextLong(), y = sc.nextLong(), z = sc.nextLong(), u = sc.nextLong();
            PhanSo a = new PhanSo(x, y);
            PhanSo b = new PhanSo(z, u);
            PhanSo tmp = a.tongps(b);
            PhanSo c = new PhanSo(tmp.getTu() * tmp.getTu(), tmp.getMau() * tmp.getMau());
            PhanSo d = new PhanSo(a.getTu() * b.getTu() * c.getTu(), a.getMau() * b.getMau() * c.getMau());
            d.rutgon();
            System.out.println(c.getTu() + "/" + c.getMau() + " " + d.getTu() + "/" + d.getMau());
        }
    }
}
