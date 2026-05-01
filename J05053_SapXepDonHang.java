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
    private String name, id;
    private long dongia, sl;

    public Store(String name, String id, long dongia, long sl) {
        this.name = name;
        this.id = id;
        this.dongia = dongia;
        this.sl = sl;
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public long getDongia() {
        return dongia;
    }

    public long getSl() {
        return sl;
    }
    
    public String stt(){
        return id.substring(1, 4);
    }
    
    public long giamgia(){
        if(id.endsWith("1")) return (long)(dongia * sl * 50 / 100.0);
        else return (long)(dongia * sl * 30 / 100.0);
    }
    
    public long thanhtien(){
        return dongia * sl - this.giamgia();
    }
}

public class J05053_SapXepDonHang {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Store[] a = new Store[n];
        for(int i=0;i<n;i++){
            sc.nextLine();
            String name = sc.nextLine(),
                   id = sc.nextLine();
            long dongia = sc.nextInt(),
                 sl = sc.nextInt();
            a[i] = new Store(name, id, dongia, sl);
        }
        Arrays.sort(a, Comparator.comparing((Store p) -> p.stt()));
        for(int i=0;i<n;i++){
            System.out.printf("%s %s %s %d %d\n", a[i].getName(), a[i].getId(), a[i].stt(), a[i].giamgia(), a[i].thanhtien());
        }
    }
}
