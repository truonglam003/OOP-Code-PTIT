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
class HS{
    private String id, name;
    private double toan, van, anh, li, hoa, sinh, su, dia, gdcd, cn;

    public HS(String id, String name, double toan, double van, double anh, double li, double hoa, double sinh, double su, double dia, double gdcd, double cn) {
        this.id = id;
        this.name = name;
        this.toan = toan;
        this.van = van;
        this.anh = anh;
        this.li = li;
        this.hoa = hoa;
        this.sinh = sinh;
        this.su = su;
        this.dia = dia;
        this.gdcd = gdcd;
        this.cn = cn;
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

    public double getVan() {
        return van;
    }

    public double getAnh() {
        return anh;
    }

    public double getLi() {
        return li;
    }

    public double getHoa() {
        return hoa;
    }

    public double getSinh() {
        return sinh;
    }

    public double getSu() {
        return su;
    }

    public double getDia() {
        return dia;
    }

    public double getGdcd() {
        return gdcd;
    }

    public double getCn() {
        return cn;
    }
    
    public double tb(){
        return (toan * 2 + van * 2 + anh + li + hoa + sinh + su + dia + gdcd + cn) / 12;
    }
    
    public String xeploai(){
        if(this.tb() < 5) return "YEU";
        else if(this.tb() < 7) return "TB";
        else if(this.tb() < 8) return "KHA";
        else if(this.tb() < 9) return "GIOI";
        else return "XUAT SAC";
    }
}

public class J05018_BangDiemHocSinh {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        HS[] a = new HS[n];
        for(int i=0;i<n;i++){
            String id = String.format("HS%02d", i + 1),
                   name = sc.nextLine();
            String[] sub = sc.nextLine().split("\\s+");
            a[i] = new HS(id, name, Double.parseDouble(sub[0]), Double.parseDouble(sub[1]), Double.parseDouble(sub[2]), Double.parseDouble(sub[3]), Double.parseDouble(sub[4]), Double.parseDouble(sub[5]), Double.parseDouble(sub[6]), Double.parseDouble(sub[7]), Double.parseDouble(sub[8]), Double.parseDouble(sub[9]));
        }
        Arrays.sort(a, Comparator.comparing((HS p) -> p.tb()).reversed());
        for(int i=0;i<n;i++){
            double tbans = Math.round(a[i].tb() * 10) / 10.0;
            System.out.printf("%s %s %.1f %s\n", a[i].getId(), a[i].getName(), tbans, a[i].xeploai());
        }
    }
}
