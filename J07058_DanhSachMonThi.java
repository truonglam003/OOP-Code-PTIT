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
class thi{
    private String id, name, type;

    public thi(String id, String name, String type) {
        this.id = id;
        this.name = name;
        this.type = type;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }
}

public class J07058_DanhSachMonThi {
    public static void main(String[] args) throws FileNotFoundException {
        File f = new File("MONHOC.in");
        Scanner sc = new Scanner(f);
        int n = Integer.parseInt(sc.nextLine());
        thi[] a = new thi[n];
        for(int i=0;i<n;i++){
            String id = sc.nextLine(),
                   name = sc.nextLine(),
                   type = sc.nextLine();
            a[i] = new thi(id, name, type);
        }
        Arrays.sort(a, Comparator.comparing((thi p) -> p.getId()));
        for(int i=0;i<n;i++){
            System.out.printf("%s %s %s\n", a[i].getId(), a[i].getName(), a[i].getType());
        }
    }
}
