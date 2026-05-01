/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author lamtr
 */
class NV{
    private String id, name;
    private long salaryday, day;
    private String chucvu;

    public NV(String id, String name, long salaryday, long day, String chucvu) {
        this.id = id;
        this.name = name;
        this.salaryday = salaryday;
        this.day = day;
        this.chucvu = chucvu;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public long getSalaryday() {
        return salaryday;
    }

    public long getDay() {
        return day;
    }

    public String getChucvu() {
        return chucvu;
    }
    
    public long salarymonth(){
        return salaryday * day;
    }
    
    public long bonus(){
        if(day < 22) return 0;
        else if(day < 25) return (long)this.salarymonth() * 10 / 100;
        else return (long)this.salarymonth() * 20 / 100;
    }
    
    public long phucap(){
        if(chucvu.equals("GD")) return 250000;
        else if(chucvu.equals("PGD")) return 200000;
        else if(chucvu.equals("TP")) return 180000;
        else return 150000;
    }
    
    public long tonglinh(){
        return this.salarymonth() + this.bonus() + this.phucap();
    }
}

public class J05038_BangKeTienLuong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        NV[] a = new NV[n];
        ArrayList<Long> money = new ArrayList<>();
        for(int i=0;i<n;i++){
            String id = String.format("NV%02d", i + 1),
                   name = sc.nextLine();
            long salaryday = sc.nextInt(),
                 day = sc.nextInt();
            sc.nextLine();
            String chucvu = sc.nextLine();
            a[i] = new NV(id, name, salaryday, day, chucvu);
        }
        long tongchiphi = 0;
        for(int i=0;i<n;i++){
            System.out.printf("%s %s %d %d %d %d\n", a[i].getId(), a[i].getName(), a[i].salarymonth(),
                                a[i].bonus(), a[i].phucap(), a[i].tonglinh());
            tongchiphi += a[i].tonglinh();
        }
        System.out.printf("Tong chi phi tien luong: %d\n", tongchiphi);
    }
}
