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
class Store{
    private String id;
    private long importg;

    public Store(String id, long importg) {
        this.id = id;
        this.importg = importg;
    }

    public String getId() {
        return id;
    }

    public long getImportg() {
        return importg;
    }
    
    public long exportg(){
        if(id.startsWith("A")) return (long)Math.round(importg * 6 / 10.0);
        else return (long)Math.round(importg * 7 / 10.0);
    }
    
    public long dongia(){
        if(id.endsWith("Y")) return 110000;
        else return 135000;
    }
    
    public long money(){
        return this.exportg() * this.dongia();
    }
    
    public long tax(){
        if(id.startsWith("A") && id.endsWith("Y")) return (long)(this.money() * 8 / 100);
        else if(id.startsWith("A") && id.endsWith("N")) return (long)(this.money() * 11 / 100);
        else if(id.startsWith("B") && id.endsWith("Y")) return (long)(this.money() * 17 / 100);
        else return (long)(this.money() * 22 / 100);
    }
}

public class J05049_LietKeXuatNhapHangTheoNhom {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Store[] a = new Store[n];
        for(int i=0;i<n;i++){
            sc.nextLine();
            String id = sc.nextLine();
            long importg = sc.nextInt();
            a[i] = new Store(id, importg);
        }
        Arrays.sort(a, Comparator.comparing((Store p) -> p.tax()).reversed());
        sc.nextLine();
        String check = sc.nextLine();
        for(int i=0;i<n;i++){
            if(a[i].getId().startsWith(check)){
                System.out.printf("%s %d %d %d %d %d\n", a[i].getId(), a[i].getImportg(), a[i].exportg(), a[i].dongia(),
                                                a[i].money(), a[i].tax());
            }
        }
    }
}
