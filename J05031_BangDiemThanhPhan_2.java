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
class SV{
    private String id, name, classname;
    private double d1, d2, d3;

    public SV(String id, String name, String classname, double d1, double d2, double d3) {
        this.id = id;
        this.name = name;
        this.classname = classname;
        this.d1 = d1;
        this.d2 = d2;
        this.d3 = d3;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getClassname() {
        return classname;
    }

    public double getD1() {
        return d1;
    }

    public double getD2() {
        return d2;
    }

    public double getD3() {
        return d3;
    }
}

public class J05031_BangDiemThanhPhan_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        SV[] a = new SV[n];
        for(int i=0;i<n;i++){
            sc.nextLine();
            String id = sc.nextLine(),
                   name = sc.nextLine(),
                   classname = sc.nextLine();
            double d1 = sc.nextDouble(),
                   d2 = sc.nextDouble(),
                   d3 = sc.nextDouble();
            a[i] = new SV(id, name, classname, d1, d2, d3);
        }
        Arrays.sort(a, Comparator.comparing((SV p) -> p.getName()));
        for(int i=0;i<n;i++){
            System.out.printf("%d %s %s %s %.1f %.1f %.1f\n", i + 1, a[i].getId(), a[i].getName(), a[i].getClassname(),
                                                    a[i].getD1(), a[i].getD2(), a[i].getD3());
        }
    }
}
