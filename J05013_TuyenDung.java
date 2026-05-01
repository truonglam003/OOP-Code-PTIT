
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
class NhanVien{
    private String id, name;
    private double lt, th;

    public NhanVien(String id, String name, double lt, double th) {
        this.id = id;
        this.name = name;
        this.lt = lt;
        this.th = th;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getLt() {
        return lt;
    }

    public double getTh() {
        return th;
    }
    
    public double diemtb(){
        if(lt > 10) lt /= 10;
        if(th > 10) th /= 10;
        return (lt + th) / 2;
    }
    
    public String xephang(){
        if(this.diemtb() < 5) return "TRUOT";
        else if(this.diemtb() < 8) return "CAN NHAC";
        else if(this.diemtb() <= 9.5) return "DAT";
        else return "XUAT SAC";
    }
}

public class J05013_TuyenDung {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        NhanVien[] a = new NhanVien[n];
        for(int i=0;i<n;i++){
            String id = String.format("TS%02d", i + 1),
                   name = sc.nextLine();
            double lt = Double.parseDouble(sc.nextLine()),
                   th = Double.parseDouble(sc.nextLine());
            a[i] = new NhanVien(id, name, lt, th);
        }
        Arrays.sort(a, Comparator.comparingDouble((NhanVien p) -> p.diemtb()).reversed());
        for(int i=0;i<n;i++){
            System.out.printf("%s %s %.2f %s\n", a[i].getId(), a[i].getName(), a[i].diemtb(), a[i].xephang());
        }
    }
}
