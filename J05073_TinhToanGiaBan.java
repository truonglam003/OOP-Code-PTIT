
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author lamtr
 */
class GiaBan{
    private String id;
    private double dongia, sl;

    public GiaBan(String id, double dongia, double sl) {
        this.id = id;
        this.dongia = dongia;
        this.sl = sl;
    }

    public String getId() {
        return id;
    }

    public double getDongia() {
        return dongia;
    }

    public double getSl() {
        return sl;
    }
    
    public double thue(){
        if(id.startsWith("T")) return dongia * sl * 29 / 100;
        else if(id.startsWith("C")) return dongia * sl * 10 / 100;
        else if(id.startsWith("D")) return dongia * sl * 8 / 100;
        else return dongia * sl * 2 / 100;
    }
    
    public double vanchuyen(){
        if(id.startsWith("T")) return dongia * sl * 4 / 100;
        else if(id.startsWith("C")) return dongia * sl * 3 / 100;
        else if(id.startsWith("D")) return dongia * sl * 2.5 / 100;
        else return dongia * sl * 0.5 / 100;
    }
    
    public double giamthue(){
        if(id.endsWith("C")) return this.thue() * 5 / 100;
        else return 0;
    }
    
    public double tong(){
        double nhap = dongia * sl + this.thue() + this.vanchuyen() - this.giamthue();
        return (nhap + nhap * 20 / 100) / sl;
    }
}

public class J05073_TinhToanGiaBan {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        GiaBan[] a = new GiaBan[n];
        for(int i=0;i<n;i++){
            String[] tmp = sc.nextLine().split("\\s+");
            a[i] = new GiaBan(tmp[0], Double.parseDouble(tmp[1]), Double.parseDouble(tmp[2]));
        }
        for(int i=0;i<n;i++){
            System.out.printf("%s %s\n", a[i].getId(), String.format("%.2f", a[i].tong()));
        }
    }
}
