/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.io.File;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

/**
 *
 * @author lamtr
 */
class SP{
    private String id, name;
    private int sellprice, guarantee;

    public SP(String id, String name, int sellprice, int guarantee) {
        this.id = id;
        this.name = name;
        this.sellprice = sellprice;
        this.guarantee = guarantee;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getSellprice() {
        return sellprice;
    }

    public int getGuarantee() {
        return guarantee;
    }
}

public class J07048_DanhSachSanPham_2 {
    public static void main(String[] args) throws FileNotFoundException {
        File f = new File("SANPHAM.in");
        Scanner sc = new Scanner(f);
        int n = Integer.parseInt(sc.nextLine());
        SP[] a = new SP[n];
        for(int i=0;i<n;i++){
            String id = sc.nextLine(),
                   name = sc.nextLine();
            int sellprice = Integer.parseInt(sc.nextLine()),
                guarantee = Integer.parseInt(sc.nextLine());
            a[i] = new SP(id, name, sellprice, guarantee);
        }
        Arrays.sort(a, Comparator.comparing((SP p) -> p.getSellprice()).reversed()
                             .thenComparing(p -> p.getId()));
        for(int i=0;i<n;i++){
            System.out.printf("%s %s %d %d\n", a[i].getId(), a[i].getName(), a[i].getSellprice(), a[i].getGuarantee());
        }
    }
}
