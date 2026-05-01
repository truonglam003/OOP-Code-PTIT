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
class MatHang{
    private int id;
    private String name, type;
    private double buy, sell;

    public MatHang(int id, String name, String type, double buy, double sell) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.buy = buy;
        this.sell = sell;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public double getBuy() {
        return buy;
    }

    public double getSell() {
        return sell;
    }
    
    public double loinhuan(){
        return sell - buy;
    }
}

public class J05010_SapXepDanhSachMatHang {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        MatHang[] a = new MatHang[n];
        for(int i=0;i<n;i++){
            int id = i + 1;
            sc.nextLine();
            String name = sc.nextLine(),
                   type = sc.nextLine();
            double buy = sc.nextDouble(),
                   sell = sc.nextDouble();
            a[i] = new MatHang(id, name, type, buy, sell);
        }
        Arrays.sort(a, Comparator.comparingDouble((MatHang p) -> p.loinhuan()).reversed());
        for(int i=0;i<n;i++){
            System.out.printf("%d %s %s %.2f\n", a[i].getId(), a[i].getName(), a[i].getType(), a[i].loinhuan());
        }
    }
}
