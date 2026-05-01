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
class MatHang{
    private String id, name, dvt;
    private int buy, sell;
    
    public MatHang(String id, String name, String dvt, int buy, int sell){
        this.id = id;
        this.name = name;
        this.dvt = dvt;
        this.buy = buy;
        this.sell = sell;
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

    public int getBuy() {
        return buy;
    }

    public int getSell() {
        return sell;
    }
}

public class J05081_DanhSachMatHang {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        MatHang[] a = new MatHang[n];
        for(int i=0;i<n;i++){
            String id = String.format("MH%03d", i + 1),
                   name = sc.nextLine(),
                   dvt = sc.nextLine();
            int buy = sc.nextInt(), sell = sc.nextInt();
            sc.nextLine();
            a[i] = new MatHang(id, name, dvt, buy, sell);
        }
        Arrays.sort(a, Comparator.comparingInt((MatHang p) -> p.getSell() - p.getBuy()).reversed()
                                 .thenComparing((MatHang p) -> p.getId()));
        for(int i=0;i<n;i++){
            System.out.printf("%s %s %s %d %d %d\n", a[i].getId(), a[i].getName(), a[i].getDvt(),
                                            a[i].getBuy(), a[i].getSell(), a[i].getSell() - a[i].getBuy());
        }
    }
}
