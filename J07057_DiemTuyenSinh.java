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
    private String id, name, ethnic;
    private double diem;
    private int region;

    public ThiSinh(String id, String name, double diem, String ethnic, int region) {
        this.id = id;
        this.name = name;
        this.ethnic = ethnic;
        this.diem = diem;
        this.region = region;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEthnic() {
        return ethnic;
    }

    public double getDiem() {
        return diem;
    }

    public int getRegion() {
        return region;
    }
    
    public double bonus(){
        double newdiem = diem;
        if(region == 1) newdiem += 1.5;
        if(region == 2) newdiem += 1;
        if(!ethnic.equals("Kinh")) newdiem += 1.5;
        return newdiem;
    }
    
    public String formatName(){
        String[] a = name.trim().split("\\s+");
        String newname = "";
        for(int i=0;i<a.length;i++){
            newname += a[i].substring(0, 1).toUpperCase() + a[i].substring(1).toLowerCase() + " ";
        }
        return newname.trim();
    }
    
    public String xeploai(){
        if(this.bonus() < 20.5) return "Truot";
        else return "Do";
    }
}

public class J07057_DiemTuyenSinh {
    public static void main(String[] args) throws FileNotFoundException {
        File f = new File("THISINH.in");
        Scanner sc = new Scanner(f);
        int n = Integer.parseInt(sc.nextLine());
        ThiSinh[] a = new ThiSinh[n];
        for(int i=0;i<n;i++){
            String id = String.format("TS%02d", i + 1),
                   name = sc.nextLine();
            double diem = Double.parseDouble(sc.nextLine());
            String ethnic = sc.nextLine();
            int region = Integer.parseInt(sc.nextLine());
            a[i] = new ThiSinh(id, name, diem, ethnic, region);
        }
        Arrays.sort(a, Comparator.comparing((ThiSinh p) -> p.bonus()).reversed()
                                .thenComparing((ThiSinh p) -> p.getId()));
        for(int i=0;i<n;i++){
            System.out.printf("%s %s %.1f %s\n", a[i].getId(), a[i].formatName(), a[i].bonus(), a[i].xeploai());
        }
    }
}
