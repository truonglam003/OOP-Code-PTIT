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
class SV{
    private String id, name, classname, birth;
    private double gpa;

    public SV(String id, String name, String classname, String birth, double gpa) {
        this.id = id;
        this.name = name;
        this.classname = classname;
        this.birth = birth;
        this.gpa = gpa;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getClassname() {
        return classname;
    }

    public String getBirth() {
        return birth;
    }

    public double getGpa() {
        return gpa;
    }
    
    public String formatDate() {
        String[] a = birth.split("/");
        if(a[0].length() == 1) a[0] = "0" + a[0];
        if(a[1].length() == 1) a[1] = "0" + a[1];
        String newbirth = a[0] + "/" + a[1] + "/" + a[2];
        return newbirth;
    }
    
    public String formatName(){
        String[] a = name.trim().split("\\s+");
        String newname = "";
        for(int i=0;i<a.length;i++){
            String tmp = a[i].substring(0, 1).toUpperCase() + a[i].substring(1).toLowerCase();
            newname += tmp + " ";
        }
        return newname.trim();
    }
}

public class J05005_DanhSachDoiTuongSinhVien_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        SV[] a = new SV[n];
        for (int i = 0; i < n; i++) {
            String id = String.format("B20DCCN%03d", i + 1);
            String name = sc.nextLine().trim();
            String classname = sc.nextLine().trim();
            String birth = sc.nextLine().trim();
            double gpa = Double.parseDouble(sc.nextLine().trim());
            a[i] = new SV(id, name, classname, birth, gpa);
        }
        Arrays.sort(a, Comparator.comparing((SV p) -> p.getGpa()).reversed());
        for(int i=0;i<n;i++){
            System.out.printf("%s %s %s %s %.2f\n", a[i].getId(), a[i].formatName(), a[i].getClassname(),
                                                    a[i].formatDate(), a[i].getGpa());
        }
    }
}
