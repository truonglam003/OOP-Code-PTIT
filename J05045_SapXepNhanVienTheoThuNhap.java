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
class NV{
    private String id, name, chucvu;
    private long salaryday, day;

    public NV(String id, String name, String chucvu, long salaryday, long day) {
        this.id = id;
        this.name = name;
        this.chucvu = chucvu;
        this.salaryday = salaryday;
        this.day = day;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getChucvu() {
        return chucvu;
    }

    public long getSalaryday() {
        return salaryday;
    }

    public long getDay() {
        return day;
    }
    
    public long mainsalary(){
        return salaryday * day;
    }
    
    public long phucap(){
        if(chucvu.equals("GD")) return 500;
        else if(chucvu.equals("PGD")) return 400;
        else if(chucvu.equals("TP")) return 300;
        else if(chucvu.equals("KT")) return 250;
        else return 100;
    }
    
    public long tamung(){
        if((this.mainsalary() + this.phucap()) * 2.0 / 3.0 < 25000.0){
            double raw = (this.mainsalary() + this.phucap()) * 2.0 / 3.0;
            return (long)(Math.round(raw / 1000.0) * 1000);
        }
        else return 25000;
    }
    
    public long remaining(){
        return this.mainsalary() + this.phucap() - this.tamung();
    }
}

public class J05045_SapXepNhanVienTheoThuNhap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        NV[] a = new NV[n];
        for(int i=0;i<n;i++){
            sc.nextLine();
            String id = String.format("NV%02d", i + 1),
                   name = sc.nextLine(),
                   chucvu = sc.nextLine();
            long salaryday = sc.nextInt(),
                 day = sc.nextInt();
            a[i] = new NV(id, name, chucvu, salaryday, day);
        }
        Arrays.sort(a, Comparator.comparing((NV p) -> p.mainsalary() + p.phucap()).reversed());
        for(int i=0;i<n;i++){
            System.out.printf("%s %s %d %d %d %d\n", a[i].getId(), a[i].getName(), a[i].phucap(), a[i].mainsalary(),
                                                            a[i].tamung(), a[i].remaining());
        }
    }
}
