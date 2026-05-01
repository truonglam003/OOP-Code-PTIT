/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 *
 * @author lamtr
 */
class SinhVien{
    private String id, name, classname, birth;
    private double gpa;
    
    public SinhVien(String id, String name, String classname, String birth, double gpa){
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
    
    public String chuanhoa(){
        String[] a = birth.split("/");
        if(a[0].length() == 1) a[0] = "0" + a[0];
        if(a[1].length() == 1) a[1] = "0" + a[1];
        String newname = a[0] + "/" + a[1] + "/" + a[2];
        return newname;
    }
}

public class J07010_DanhSachSinhVienTrongFile {
    public static void main(String[] args) throws FileNotFoundException {
        File f = new File("SV.in");
        Scanner sc = new Scanner(f);
        int n = Integer.parseInt(sc.nextLine());
        SinhVien[] sv = new SinhVien[n];
        for(int i=0;i<n;i++){
            String id = String.format("B20DCCN%03d", i + 1),
                   name = sc.nextLine(),
                   classname = sc.nextLine(),
                   birth = sc.nextLine();
            double gpa = Double.parseDouble(sc.nextLine());
            sv[i] = new SinhVien(id, name, classname, birth, gpa);
        }
        for(int i=0;i<n;i++) System.out.printf("%s %s %s %s %.2f\n", sv[i].getId(), sv[i].getName(),
                                                sv[i].getClassname(), sv[i].chuanhoa(), sv[i].getGpa());
    }
}
