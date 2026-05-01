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
class KH{
    private String id, SD;
    private long oldsd, newsd;

    public KH(String id, String SD, long oldsd, long newsd) {
        this.id = id;
        this.SD = SD;
        this.oldsd = oldsd;
        this.newsd = newsd;
    }

    public String getId() {
        return id;
    }

    public String getSD() {
        return SD;
    }

    public long getOldsd() {
        return oldsd;
    }

    public long getNewsd() {
        return newsd;
    }
    
    public long heso(){
        if(SD.equals("KD")) return 3;
        else if(SD.equals("NN")) return 5;
        else if(SD.equals("TT")) return 4;
        else return 2;
    }
    
    public long thanhtien(){
        return (newsd - oldsd) * this.heso() * 550;
    }
    
    public long phutroi(){
        if(newsd - oldsd < 50) return 0;
        else if(newsd - oldsd <= 100) return (long)Math.round(this.thanhtien() * 35 / 100.0);
        else return this.thanhtien();
    }
    
    public long tong(){
        return this.thanhtien() + this.phutroi();
    }
}

public class J05051_SapXepBangTinhTienDien {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        KH[] a = new KH[n];
        for(int i=0;i<n;i++){
            sc.nextLine();
            String id = String.format("KH%02d", i + 1),
                   SD = sc.nextLine();
            long oldsd = sc.nextInt(),
                 newsd = sc.nextInt();
            a[i] = new KH(id, SD, oldsd, newsd);
        }
        Arrays.sort(a, Comparator.comparing((KH p) -> p.tong()).reversed());
        for(int i=0;i<n;i++){
            System.out.printf("%s %d %d %d %d\n", a[i].getId(), a[i].heso(), a[i].thanhtien(), a[i].phutroi(), a[i].tong());
        }
    }
}
