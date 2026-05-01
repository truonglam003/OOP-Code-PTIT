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
class ThiSinh{
    private String id, name;
    private double toan, li, hoa;

    public ThiSinh(String id, String name, double toan, double li, double hoa) {
        this.id = id;
        this.name = name;
        this.toan = toan;
        this.li = li;
        this.hoa = hoa;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getToan() {
        return toan;
    }

    public double getLi() {
        return li;
    }

    public double getHoa() {
        return hoa;
    }
    
    public double diemuutien(){
        String kv = id.substring(0, 3);
        if(kv == "KV1") return 0.5;
        else if(kv == "KV2") return 1.0;
        else return 2.5;
    }
    
    public String formatName(){
        String[] a = name.trim().split("\\s+");
        String newname = "";
        for(int i=0;i<a.length;i++){
            newname += a[i].substring(0, 1).toUpperCase() + a[i].substring(1).toLowerCase() + " ";
        }
        return newname.trim();
    }
    
    public double diemxettuyen(){
        return toan * 2 + li + hoa + this.diemuutien();
    }
}

public class J07052_DanhSachTrungTuyen {
    public static String formatNumber(double x){
        if(Math.abs(x - Math.round(x)) < 1e-9){
            return String.valueOf((long)Math.round(x)); 
        }
        else return String.format("%.1f", x);
    }
    
    public static void main(String[] args) throws FileNotFoundException {
        File f = new File("THISINH.in");
        Scanner sc = new Scanner(f);
        int n = Integer.parseInt(sc.nextLine());
        ThiSinh[] a = new ThiSinh[n];
        for(int i=0;i<n;i++){
            String id = sc.nextLine(),
                   name = sc.nextLine();
            double toan = Double.parseDouble(sc.nextLine()),
                   li = Double.parseDouble(sc.nextLine()),
                   hoa = Double.parseDouble(sc.nextLine());
            a[i] = new ThiSinh(id, name, toan, li, hoa);
        }
        int chitieu = Integer.parseInt(sc.nextLine());
        Arrays.sort(a, Comparator.comparing((ThiSinh p) -> p.diemxettuyen()).reversed()
                            .thenComparing((ThiSinh p) -> p.getId()));
        System.out.printf("%.1f\n", a[chitieu - 1].diemxettuyen());
        for(int i=0;i<n;i++){
            System.out.printf("%s %s %s %s ", a[i].getId(), a[i].formatName(), formatNumber(a[i].diemuutien()), formatNumber(a[i].diemxettuyen()));
            if(a[i].diemxettuyen() >= a[chitieu - 1].diemxettuyen()){
                System.out.println("TRUNG TUYEN");
            }
            else System.out.println("TRUOT");
        }
    }
}
