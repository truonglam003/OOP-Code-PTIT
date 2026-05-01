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
class MatHang{
    private String id, name, group;
    private double buy, sell;

    public MatHang(String id, String name, String group, double buy, double sell) {
        this.id = id;
        this.name = name;
        this.group = group;
        this.buy = buy;
        this.sell = sell;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getGroup() {
        return group;
    }

    public double getBuy() {
        return buy;
    }

    public double getSell() {
        return sell;
    }
}

public class J07050_SapXepMatHang {
    public static void main(String[] args) throws FileNotFoundException {
        File f = new File("MATHANG.in");
        Scanner sc = new Scanner(f);
        int n = Integer.parseInt(sc.nextLine());
        MatHang[] a = new MatHang[n];
        for(int i=0;i<n;i++){
            String id = String.format("MH%02d", i + 1),
                   name = sc.nextLine(),
                   group = sc.nextLine();
            double buy = Double.parseDouble(sc.nextLine()),
                   sell = Double.parseDouble(sc.nextLine());
            a[i] = new MatHang(id, name, group, buy, sell);
        }
        Arrays.sort(a, Comparator.comparing((MatHang p) -> p.getSell() - p.getBuy()).reversed());
        for(int i=0;i<n;i++){
            System.out.printf("%s %s %s %.2f\n", a[i].getId(), a[i].getName(), a[i].getGroup(), a[i].getSell() - a[i].getBuy());
        }
    }
}
