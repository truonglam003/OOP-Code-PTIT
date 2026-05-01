
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author lamtr
 */
class Grocery{
    private String id, name;
    private long sl, dongia, chietkhau;

    public Grocery(String id, String name, long sl, long dongia, long chietkhau) {
        this.id = id;
        this.name = name;
        this.sl = sl;
        this.dongia = dongia;
        this.chietkhau = chietkhau;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public long getSl() {
        return sl;
    }

    public long getDongia() {
        return dongia;
    }

    public long getChietkhau() {
        return chietkhau;
    }
    
    public long tong(){
        return dongia * sl - chietkhau;
    }
}

public class J05012_TinhTien {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        Grocery[] a = new Grocery[n];
        for(int i=0;i<n;i++){
            String id = sc.nextLine(),
                   name = sc.nextLine();
            long sl = Long.parseLong(sc.nextLine()),
                 dongia = Long.parseLong(sc.nextLine()),
                 chietkhau = Long.parseLong(sc.nextLine());
            a[i] = new Grocery(id, name, sl, dongia, chietkhau);
        }
        Arrays.sort(a, Comparator.comparingLong((Grocery p) -> p.tong()).reversed());
        for(int i=0;i<n;i++){
            System.out.printf("%s %s %d %d %d %d\n", a[i].getId(), a[i].getName(), a[i].getSl(), a[i].getDongia(), a[i].getChietkhau(), a[i].tong());
        }
    }
}
