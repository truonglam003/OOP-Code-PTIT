
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author lamtr
 */
class GV{
    private String id, name, xt;
    private double tin, chuyen;

    public GV(String id, String name, String xt, double tin, double chuyen) {
        this.id = id;
        this.name = name;
        this.xt = xt;
        this.tin = tin;
        this.chuyen = chuyen;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getXt() {
        return xt;
    }

    public double getTin() {
        return tin;
    }

    public double getChuyen() {
        return chuyen;
    }
    
    public String mon(){
        if(xt.substring(0, 1).equals("A")) return "TOAN";
        else if(xt.substring(0, 1).equals("B")) return "LY";
        else return "HOA";
    }
    
    public double uutien(){
        if(xt.substring(1).equals("1")) return 2.0;
        else if(xt.substring(1).equals("2")) return 1.5;
        else if(xt.substring(1).equals("3")) return 1.0;
        else return 0;
    }
    
    public double tong(){
        return tin * 2 + chuyen + this.uutien();
    }
    
    public String xettuyen(){
        if(this.tong() >= 18.0) return "TRUNG TUYEN";
        else return "LOAI";
    }
}

public class J05014_TuyenGiaoVien {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        GV[] a = new GV[n];
        for(int i=0;i<n;i++){
            String id = String.format("GV%02d", i + 1),
                   name = sc.nextLine(),
                   xt = sc.nextLine();
            double tin = Double.parseDouble(sc.nextLine()),
                   chuyen = Double.parseDouble(sc.nextLine());
            a[i] = new GV(id, name, xt, tin, chuyen);
        }
        Arrays.sort(a, Comparator.comparingDouble((GV p) -> p.tong()).reversed());
        for(int i=0;i<n;i++){
            System.out.printf("%s %s %s %.1f %s\n", a[i].getId(), a[i].getName(), a[i].mon(), a[i].tong(), a[i].xettuyen());
        }
    }
}
