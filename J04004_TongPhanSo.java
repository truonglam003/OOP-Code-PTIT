/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.util.Scanner;

class PhanSo {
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

public class J04004_TongPhanSo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long a = sc.nextLong();
        long b = sc.nextLong();
        long c = sc.nextLong();
        long d = sc.nextLong();
        PhanSo ps1 = new PhanSo(a, b);
        PhanSo ps2 = new PhanSo(c, d);
        PhanSo ans = ps1.tongps(ps2);
        System.out.println(ans.getTu() + "/" + ans.getMau());
    }
}
