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
class MonHoc{
    private String id, name;
    private int tinchi;

    public MonHoc(String id, String name, int tinchi) {
        this.id = id;
        this.name = name;
        this.tinchi = tinchi;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getTinchi() {
        return tinchi;
    }
}

public class J07034_DanhSachMonHoc {
    public static void main(String[] args) throws FileNotFoundException {
        File f = new File("MONHOC.in");
        Scanner sc = new Scanner(f);
        int n = Integer.parseInt(sc.nextLine());
        MonHoc[] a = new MonHoc[n];
        for(int i=0;i<n;i++){
            String id = sc.nextLine(),
                   name = sc.nextLine();
            int tinchi = Integer.parseInt(sc.nextLine());
            a[i] = new MonHoc(id, name, tinchi);
        }
        Arrays.sort(a, Comparator.comparing((MonHoc p) -> p.getName()));
        for(int i=0;i<n;i++){
            System.out.printf("%s %s %d\n", a[i].getId(), a[i].getName(), a[i].getTinchi());
        }
    }
}
