/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

/**
 *
 * @author lamtr
 */
class LoaiPhong implements Comparable<LoaiPhong> {
    private String id, name;
    private int dongia;
    private double phipv;

    public LoaiPhong(String s) {
        String[] tp = s.split("\\s+");
        this.id = tp[0];
        this.name = tp[1];
        this.dongia = Integer.parseInt(tp[2]);
        this.phipv = Double.parseDouble(tp[3]);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getDongia() {
        return dongia;
    }

    public double getPhipv() {
        return phipv;
    }
    
    @Override
    public int compareTo(LoaiPhong o){
        return this.name.compareTo(o.name);  // sắp xếp theo tên
    }

    @Override
    public String toString() {
        return id + " " + name + " " + dongia + " " + String.format("%.2f", phipv);
    }
}

public class J07045_LoaiPhong {
    public static void main(String[] args) throws IOException {
        ArrayList<LoaiPhong> ds = new ArrayList<>();
        Scanner in = new Scanner(new File("PHONG.in"));
        int n = Integer.parseInt(in.nextLine());
        while(n-->0){
            ds.add(new LoaiPhong(in.nextLine()));
        }
        Collections.sort(ds);
        for(LoaiPhong tmp : ds){
            System.out.println(tmp);
        }
    }
}
