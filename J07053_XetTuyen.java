/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

/**
 *
 * @author lamtr
 */
class ThiSinh{
    private String id, name, birth;
    private double lithuyet, thuchanh;

    public ThiSinh(String id, String name, String birth, double lithuyet, double thuchanh) {
        this.id = id;
        this.name = name;
        this.birth = birth;
        this.lithuyet = lithuyet;
        this.thuchanh = thuchanh;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getBirth() {
        return birth;
    }

    public double getLithuyet() {
        return lithuyet;
    }

    public double getThuchanh() {
        return thuchanh;
    }
    
    public String formatName(){
        String[] a = name.trim().split("\\s+");
        String newname = "";
        for(int i=0;i<a.length;i++){
            newname += a[i].substring(0, 1).toUpperCase() + a[i].substring(1).toLowerCase() + " ";
        }
        return newname.trim();
    }
    
    public int diemTB(){
        double tb = (lithuyet + thuchanh) / 2.0;
        if(lithuyet >= 8.0 && thuchanh >= 8.0) tb += 1.0;
        else if(lithuyet >= 7.5 && thuchanh >= 7.5) tb += 0.5;
        if(tb > 10.0) return 10;
        else return (int)Math.round(tb);
    }
    
    public String xeploai(){
        if(this.diemTB() < 5) return "Truot";
        else if(this.diemTB() <= 6) return "Trung binh";
        else if(this.diemTB() == 7) return "Kha";
        else if(this.diemTB() == 8) return "Gioi";
        else return "Xuat sac";
    }
    
    public int tuoi(){
        String[] newenter = birth.split("/");
        String[] newout = "01/01/2022".split("/");
        LocalDate start = LocalDate.of(Integer.parseInt(newenter[2]), Integer.parseInt(newenter[1]), Integer.parseInt(newenter[0]));
        LocalDate end = LocalDate.of(Integer.parseInt(newout[2]), Integer.parseInt(newout[1]), Integer.parseInt(newout[0]));
        return (int) ChronoUnit.YEARS.between(start, end);
    }
}

public class J07053_XetTuyen {
    public static void main(String[] args) throws FileNotFoundException {
        File f = new File("XETTUYEN.in");
        Scanner sc = new Scanner(f);
        int n = Integer.parseInt(sc.nextLine());
        ThiSinh[] a = new ThiSinh[n];
        for(int i=0;i<n;i++){
            String id = String.format("PH%02d", i + 1),
                   name = sc.nextLine(),
                   birth = sc.nextLine();
            double lithuyet = Double.parseDouble(sc.nextLine()),
                   thuchanh = Double.parseDouble(sc.nextLine());
            a[i] = new ThiSinh(id, name, birth, lithuyet, thuchanh);
        }
        for(int i=0;i<n;i++){
            System.out.printf("%s %s %d %d %s\n", a[i].getId(), a[i].formatName(), a[i].tuoi(), a[i].diemTB(),
                                                                                            a[i].xeploai());
        }
    }
}
