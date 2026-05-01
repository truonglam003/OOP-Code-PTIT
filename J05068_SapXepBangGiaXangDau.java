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
class Xang{
    private String id;
    private long sl;

    public Xang(String id, long sl) {
        this.id = id;
        this.sl = sl;
    }

    public String getId() {
        return id;
    }

    public long getSl() {
        return sl;
    }
    
    public String hang(){
        if(id.endsWith("BP")) return "British Petro";
        else if(id.endsWith("ES")) return "Esso";
        else if(id.endsWith("SH")) return "Shell";
        else if(id.endsWith("CA")) return "Castrol";
        else if(id.endsWith("MO")) return "Mobil";
        else return "Trong Nuoc";
    }
    
    public long dongia(){
       if(id.startsWith("N")) return 9700;
       else if(id.startsWith("D")) return 11200;
       else return 128000;
    }
    
    public long thue(){
        if(id.endsWith("TN")) return 0;
        else if(id.startsWith("N")) return (long)this.dongia() * sl * 2 / 100;
        else if(id.startsWith("D")) return (long)this.dongia() * sl * 35 / 1000;
        else return (long)this.dongia() * sl * 3 / 100;
    }
    
    public long thanhtien(){
        return this.dongia() * sl + this.thue();
    }
}

public class J05068_SapXepBangGiaXangDau {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        Xang[] a = new Xang[n];
        for(int i=0;i<n;i++){
            String in = sc.nextLine();
            String[] tmp = in.split("\\s+");
            a[i] = new Xang(tmp[0], Long.parseLong(tmp[1]));
        }
        Arrays.sort(a, Comparator.comparing((Xang p) -> p.thanhtien()).reversed());
        for(int i=0;i<n;i++){
            System.out.printf("%s %s %d %d %d\n", a[i].getId(), a[i].hang(), a[i].dongia(), a[i].thue(), a[i].thanhtien());
        }
    }
}
