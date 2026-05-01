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
class NV{
    private String id, name;
    private int sv;

    public NV(String id, String name, int sv) {
        this.id = id;
        this.name = name;
        this.sv = sv;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getSv() {
        return sv;
    }
}

public class J05028_DanhSachDoanhNghiepNhanSinhVienThucTap_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        NV[] a = new NV[n];
        for(int i=0;i<n;i++){
            sc.nextLine();
            String id = sc.nextLine(),
                   name = sc.nextLine();
            int sv = sc.nextInt();
            a[i] = new NV(id, name, sv);
        }
        Arrays.sort(a, Comparator.comparingInt((NV p) -> p.getSv()).reversed()
                             .thenComparing((NV p) -> p.getId()));
        for(int i=0;i<n;i++){
            System.out.printf("%s %s %d\n", a[i].getId(), a[i].getName(), a[i].getSv());
        }
    }
}
