/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.util.Scanner;

/**
 *
 * @author lamtr
 */
class SinhVien{
    private String name, classname, birth;
    private double gpa;
    
    public SinhVien(String name, String classname, String birth, double gpa){
        this.name = name;
        this.classname = classname;
        this.birth = birth;
        this.gpa = gpa;
    }
    
    public String getName(){
        return name;
    }
    
    public String getClassname(){
        return classname;
    }
    
    public String getBirth(){
        return birth;
    }
    
    public double getGpa(){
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

public class J04006_KhaiBaoLopSinhVien {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine(),
               classname = sc.nextLine(),
               birth = sc.nextLine();
        double gpa = sc.nextDouble();
        SinhVien sv = new SinhVien(name, classname, birth, gpa);
        System.out.printf("B20DCCN001 %s %s %s %.2f", name, classname, sv.chuanhoa(), gpa);
    }
}
