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
    
    public String formatName(){
        String[] tmp = name.trim().split("\\s+");
        String ans = "";
        for(int i=0;i<tmp.length;i++){
            ans += tmp[i].substring(0, 1).toUpperCase() + tmp[i].substring(1).toLowerCase() + " ";
        }
        return ans.trim();
    }
    
    public String formatDate(){
        String[] tmp = birth.split("/");
        String ans = "";
        if(tmp[0].length() == 1) tmp[0] = '0' + tmp[0];
        if(tmp[1].length() == 1) tmp[1] = '0' + tmp[1];
        ans += tmp[0] + "/" + tmp[1] + "/" + tmp[2];
        return ans;
    }
}

public class J07018_ChuanHoaDanhSachSinhVien {
    public static void main(String[] args) throws FileNotFoundException{
        Scanner sc = new Scanner(new File("SINHVIEN.in"));
        int n = Integer.parseInt(sc.nextLine());
        SV[] a = new SV[n];
        for(int i=0;i<n;i++){
            String id = String.format("B20DCCN%03d", i + 1),
                   name = sc.nextLine(),
                   classname = sc.nextLine(),
                   birth = sc.nextLine();
            double gpa = Double.parseDouble(sc.nextLine());
            a[i] = new SV(id, name, classname, birth, gpa);
        }
        for(int i=0;i<n;i++){
            System.out.printf("%s %s %s %s %.2f\n", a[i].getId(), a[i].formatName(), a[i].getClassname(), a[i].formatDate(), a[i].getGpa());
        }
    }
}
