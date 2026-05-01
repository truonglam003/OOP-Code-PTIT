/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.util.Scanner;

/**
 *
 * @author lamtr
 */
class GV{
    private String id, name;
    private long salary;

    public GV(String id, String name, long salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public long getSalary() {
        return salary;
    }
    
    public long heso(){
        return Integer.parseInt(id.substring(2));
    }
    
    public long phucap(){
        if(id.substring(0, 2).equals("HT")) return 2000000;
        else if(id.substring(0, 2).equals("HP")) return 900000;
        else return 500000;
    }
    
    public long thunhap(){
        return salary * this.heso() + this.phucap();
    }
}

public class J05064_BangThuNhapGiaoVien {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        GV[] a = new GV[n];
        int cntHT = 0, cntHP = 0;
        for(int i=0;i<n;i++){
            sc.nextLine();
            String id = sc.nextLine(),
                   name = sc.nextLine();
            long salary = sc.nextInt();
            if(id.substring(0, 2).equals("HT")) cntHT++;
            else if(id.substring(0, 2).equals("HP")) cntHP++;
            if(id.substring(0, 2).equals("HT") && cntHT == 1) a[i] = new GV(id, name, salary);
            else if(id.substring(0, 2).equals("HP") && cntHP <= 2) a[i] = new GV(id, name, salary);
            else if(!id.substring(0, 2).equals("HP") && !id.substring(0, 2).equals("HT")) a[i] = new GV(id, name, salary);
        }
        for(int i=0;i<n;i++){
            if(a[i] != null) System.out.printf("%s %s %d %d %d\n", a[i].getId(), a[i].getName(), a[i].heso(), a[i].phucap(), a[i].thunhap());
        }
    }
}
