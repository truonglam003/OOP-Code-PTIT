/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.io.File;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

/**
 *
 * @author lamtr
 */
class sv{
    private String id, name;
    private int diem1, diem2, diem3;
    
    public sv(String id, String name, int diem1, int diem2, int diem3) {
        this.id = id;
        this.name = name;
        this.diem1 = diem1;
        this.diem2 = diem2;
        this.diem3 = diem3;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getDiem1() {
        return diem1;
    }

    public int getDiem2() {
        return diem2;
    }

    public int getDiem3() {
        return diem3;
    }
    
    public double diemTB(){
        return (double)(diem1 * 3 + diem2 * 3 + diem3 * 2) / 8.0;
    }
    
    public String formatName(){
        String[] a = name.trim().split("\\s+");
        String newname = "";
        for(int i=0;i<a.length;i++){
            newname += a[i].substring(0, 1).toUpperCase() + a[i].substring(1).toLowerCase() + " ";
        }
        return newname.trim();
    }
}

public class J07054_TinhDiemTrungBinh {
    public static void main(String[] args) throws FileNotFoundException {
        File f = new File("BANGDIEM.in");
        Scanner sc = new Scanner(f);
        int n = Integer.parseInt(sc.nextLine());
        sv[] a = new sv[n];
        for(int i=0;i<n;i++){
            String id = String.format("SV%02d", i + 1),
                   name = sc.nextLine();
            int diem1 = Integer.parseInt(sc.nextLine()), 
                diem2 = Integer.parseInt(sc.nextLine()),
                diem3 = Integer.parseInt(sc.nextLine());
            a[i] = new sv(id, name, diem1, diem2, diem3);
        }
        Arrays.sort(a, Comparator.comparing((sv p) -> p.diemTB()).reversed());
        int rank = 1;
        System.out.printf("%s %s %.2f %d\n", a[0].getId(), a[0].formatName(), a[0].diemTB(), rank);
        for(int i=1;i<n;i++){
            if(a[i].diemTB() == a[i - 1].diemTB()){
                System.out.printf("%s %s %.2f %d\n", a[i].getId(), a[i].formatName(), a[i].diemTB(), rank);
            }
            else{
                System.out.printf("%s %s %.2f %d\n", a[i].getId(), a[i].formatName(), a[i].diemTB(), i + 1);
                rank = i + 1;
            }
        }
    }
}
