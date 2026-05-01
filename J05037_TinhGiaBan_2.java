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
class Grocery{
    private String id, name, dvt;
    private long nhap, sl;

    public Grocery(String id, String name, String dvt, long nhap, long sl) {
        this.id = id;
        this.name = name;
        this.dvt = dvt;
        this.nhap = nhap;
        this.sl = sl;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDvt() {
        return dvt;
    }

    public long getNhap() {
        return nhap;
    }

    public long getSl() {
        return sl;
    }
    
    public long phivanchuyen() {
        return Math.round((double) nhap * sl * 5.0 / 100.0);
    }
    
    public long thanhtien() {
        return Math.round((double) nhap * sl + (double) phivanchuyen());
    }
    
    public long giaban() {
        double raw = (thanhtien() * 1.02) / sl;
        return (long) (Math.ceil(raw / 100.0) * 100);
    }
}

public class J05037_TinhGiaBan_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Grocery[] a = new Grocery[n];
        for(int i=0;i<n;i++){
            sc.nextLine();
            String id = String.format("MH%02d", i + 1),
                   name = sc.nextLine(),
                   dvt = sc.nextLine();
            long nhap = sc.nextInt(),
                 sl = sc.nextInt();
            a[i] = new Grocery(id, name, dvt, nhap, sl);
        }
        Arrays.sort(a, Comparator.comparing((Grocery p) -> p.giaban()).reversed());
        for(int i=0;i<n;i++){
            System.out.printf("%s %s %s %d %d %d\n", a[i].getId(), a[i].getName(), a[i].getDvt(), a[i].phivanchuyen(),
                                        a[i].thanhtien(), a[i].giaban());
        }
    }
}
