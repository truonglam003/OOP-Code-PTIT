/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

/**
 *
 * @author lamtr
 */
class Times{
    private int h, m, s;
    
    public Times(int h, int m, int s){
        this.h = h;
        this.m = m;
        this.s = s;
    }

    public int getH() {
        return h;
    }

    public int getM() {
        return m;
    }

    public int getS() {
        return s;
    }
}

public class J05033_SapXepThoiGian {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Times[] a = new Times[n];
        for(int i=0;i<n;i++){
            int hour = sc.nextInt(), minute = sc.nextInt(), second = sc.nextInt();
            a[i] = new Times(hour, minute, second);
        }
        Arrays.sort(a, Comparator.comparingInt((Times p) -> p.getH())
                                 .thenComparing((Times p) -> p.getM())
                                 .thenComparing((Times p) -> p.getS()));
        for(int i=0;i<n;i++){
            System.out.printf("%d %d %d\n", a[i].getH(), a[i].getM(), a[i].getS());
        }
    }
}
