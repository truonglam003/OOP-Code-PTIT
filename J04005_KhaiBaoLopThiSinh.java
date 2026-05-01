/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.util.Scanner;

/**
 *
 * @author lamtr
 */
class ThiSinh{
    private String name, birth;
    private double diem1, diem2, diem3;
    
    public ThiSinh(String name, String birth, double diem1, double diem2, double diem3){
        this.name = name;
        this.birth = birth;
        this.diem1 = diem1;
        this.diem2 = diem2;
        this.diem3 = diem3;
    }
    
    public String getName(){
        return name;
    }
    
    public String getBirth(){
        return birth;
    }
    
    public double getDiem1(){
        return diem1;
    }
    
    public double getDiem2(){
        return diem2;
    }
    
    public double getDiem3(){
        return diem3;
    }
    
    public double tongdiem(){
        return diem1 + diem2 + diem3;
    }
}

public class J04005_KhaiBaoLopThiSinh {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine(),
               birth = sc.nextLine();
        double diem1 = sc.nextDouble(),
               diem2 = sc.nextDouble(),
               diem3 = sc.nextDouble();
        ThiSinh ans = new ThiSinh(name, birth, diem1, diem2, diem3);
        System.out.printf("%s %s %.1f\n", ans.getName(), ans.getBirth(), ans.tongdiem());
    }
}
