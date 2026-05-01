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
class gv{
    private String id, name, lithuyet, thuchanh;
    private int tinchi;

    public gv(String id, String name, int tinchi, String lithuyet, String thuchanh) {
        this.id = id;
        this.name = name;
        this.tinchi = tinchi;
        this.lithuyet = lithuyet;
        this.thuchanh = thuchanh;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getTinchi() {
        return tinchi;
    }

    public String getLithuyet() {
        return lithuyet;
    }

    public String getThuchanh() {
        return thuchanh;
    }
    
    public boolean check(){
        return thuchanh.equals("Truc tuyen") || thuchanh.contains(".ptit.edu.vn");
    }
}

public class J07073_DangKyHinhThucGiangDay {
    public static void main(String[] args) throws FileNotFoundException {
        File f = new File("MONHOC.in");
        Scanner sc = new Scanner(f);
        int n = Integer.parseInt(sc.nextLine());
        gv[] a = new gv[n];
        for(int i=0;i<n;i++){
            String id = sc.nextLine(),
                   name = sc.nextLine();
            int tinchi = Integer.parseInt(sc.nextLine());
            String lithuyet = sc.nextLine(),
                   thuchanh = sc.nextLine();
            a[i] = new gv(id, name, tinchi, lithuyet, thuchanh);
        }
        Arrays.sort(a, Comparator.comparing((gv p) -> p.getId()));
        for(int i=0;i<a.length;i++){
            if(a[i].check()) System.out.printf("%s %s %d %s %s\n", a[i].getId(), a[i].getName(), 
                                                a[i].getTinchi(), a[i].getLithuyet(), a[i].getThuchanh());
        }
    }
}
