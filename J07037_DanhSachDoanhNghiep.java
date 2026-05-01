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
class DoanhNghiep{
    private String id, name;
    private int sl;

    public DoanhNghiep(String id, String name, int sl) {
        this.id = id;
        this.name = name;
        this.sl = sl;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getSl() {
        return sl;
    }
}

public class J07037_DanhSachDoanhNghiep {
    public static void main(String[] args) throws FileNotFoundException {
        File f = new File("DN.in");
        Scanner sc = new Scanner(f);
        int n = Integer.parseInt(sc.nextLine());
        DoanhNghiep[] a = new DoanhNghiep[n];
        for(int i=0;i<n;i++){
            String id = sc.nextLine(),
                   name = sc.nextLine();
            int sl = Integer.parseInt(sc.nextLine());
            a[i] = new DoanhNghiep(id, name, sl);
        }
        Arrays.sort(a, Comparator.comparing((DoanhNghiep p) -> p.getId()));
        for(int i=0;i<n;i++){
            System.out.printf("%s %s %d\n", a[i].getId(), a[i].getName(), a[i].getSl());
        }
    }
}
