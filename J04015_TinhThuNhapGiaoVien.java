/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.util.Scanner;

/**
 *
 * @author lamtr
 */
class GiaoVien{
    private String id, name;
    private long salary;
    
    public GiaoVien(String id, String name, long salary){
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
    
    public long getphucap(){
        String tmp = id.substring(0, 2);
        long pc;
        if(tmp.equals("HT")) pc = 2000000;
        else if(tmp.equals("HP")) pc = 900000;
        else pc = 500000;
        return pc;
    }
    
    public long getheso(){
        String tmp = id.substring(2);
        long n = Long.parseLong(tmp);
        return n;
    }
}

public class J04015_TinhThuNhapGiaoVien {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String id = sc.nextLine(),
               name = sc.nextLine();
        long salary = sc.nextLong();
        GiaoVien gv = new GiaoVien(id, name, salary);
        System.out.printf("%s %s %d %d %d\n", gv.getId(), gv.getName(), gv.getheso(), gv.getphucap(),
                                               gv.getSalary() * gv.getheso() + gv.getphucap());
    }
}
