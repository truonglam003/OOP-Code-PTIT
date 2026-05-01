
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
class HoaDon{
    private String id, name;
    private int oldidx, newidx;

    public HoaDon(String id, String name, int oldidx, int newidx) {
        this.id = id;
        this.name = name;
        this.oldidx = oldidx;
        this.newidx = newidx;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getOldidx() {
        return oldidx;
    }

    public int getNewidx() {
        return newidx;
    }
    
    public int tong(){
        int so = newidx - oldidx;
        int base;
        if (so <= 50) base = so * 100;
        else if (so <= 100) base = 50 * 100 + (so - 50) * 150;
        else base = 50 * 100 + 50 * 150 + (so - 100) * 200;
        double fee;
        if (so <= 50) fee = base * 0.02;
        else if (so <= 100) fee = base * 0.03;
        else fee = base * 0.05;
        return (int)Math.round(base + fee);
    }
}

public class J05017_HoaDonTienNuoc {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        HoaDon[] a = new HoaDon[n];
        for(int i=0;i<n;i++){
            String id = String.format("KH%02d", i + 1),
                   name = sc.nextLine();
            int oldidx = Integer.parseInt(sc.nextLine()),
                newidx = Integer.parseInt(sc.nextLine());
            a[i] = new HoaDon(id, name, oldidx, newidx);
        }
        Arrays.sort(a, Comparator.comparing((HoaDon p) -> p.tong()).reversed());
        for(int i=0;i<n;i++){
            System.out.printf("%s %s %d\n", a[i].getId(), a[i].getName(), a[i].tong());
        }
    }
}
