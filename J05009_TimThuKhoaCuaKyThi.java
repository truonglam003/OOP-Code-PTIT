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
class ThiSinh{
    private int id;
    private String name, birth;
    private double mon1, mon2, mon3;

    public ThiSinh(int id, String name, String birth, double mon1, double mon2, double mon3) {
        this.id = id;
        this.name = name;
        this.birth = birth;
        this.mon1 = mon1;
        this.mon2 = mon2;
        this.mon3 = mon3;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getBirth() {
        return birth;
    }

    public double getMon1() {
        return mon1;
    }

    public double getMon2() {
        return mon2;
    }

    public double getMon3() {
        return mon3;
    }

    public double tong(){
        return mon1 + mon2 + mon3;
    }
}

public class J05009_TimThuKhoaCuaKyThi {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ThiSinh[] a = new ThiSinh[n];
        for(int i=0;i<n;i++){
            int id = i + 1;
            sc.nextLine();
            String name = sc.nextLine(),
                   birth = sc.nextLine();
            double mon1 = sc.nextDouble(),
                   mon2 = sc.nextDouble(),
                   mon3 = sc.nextDouble();
            a[i] = new ThiSinh(id, name, birth, mon1, mon2, mon3);
        }
        Arrays.sort(a, Comparator.comparing((ThiSinh p) -> p.tong()).reversed());
        for(int i=0;i<n;i++){
            if(a[i].tong() < a[0].tong()) break;
            System.out.printf("%d %s %s %.1f\n", a[i].getId(), a[i].getName(), a[i].getBirth(),
                                                a[i].tong());
        }
    }
}
