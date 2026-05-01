/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

/**
 *
 * @author lamtr
 */
public class J07071_TenVietTat {
    public static String vietTat(String hoTen) {
        String[] parts = hoTen.trim().split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < parts.length; i++) {
            sb.append(Character.toUpperCase(parts[i].charAt(0)));
            if (i < parts.length - 1) sb.append('.');
        }
        return sb.toString();
    }
    
    public static boolean khop(String pattern, String abbr) {
        if (pattern.length() != abbr.length()) return false;
        boolean usedStar = false;
        for (int i = 0; i < pattern.length(); i++) {
            char p = pattern.charAt(i);
            char a = abbr.charAt(i);
            if (p == '*') {
                if (usedStar) return false;
                usedStar = true;
                continue;
            }
            if (p != a) return false;
        }
        return true;
    }
    
    public static int compareName(String a, String b) {
        String[] pa = a.split("\\s+");
        String[] pb = b.split("\\s+");
        String tenA = pa[pa.length - 1];
        String tenB = pb[pb.length - 1];
        int cmp = tenA.compareToIgnoreCase(tenB);
        if (cmp != 0) return cmp;
        return a.compareToIgnoreCase(b);
    }
    
    public static void main(String[] args) throws FileNotFoundException{
        Scanner sc = new Scanner(new File("DANHSACH.in"));
        int n = Integer.parseInt(sc.nextLine().trim());
        List<String> danhSach = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            danhSach.add(sc.nextLine().trim());
        }
        int m = Integer.parseInt(sc.nextLine().trim());
        List<String> vietTatList = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            vietTatList.add(sc.nextLine().trim());
        }
        Map<String, String> mapVietTat = new HashMap<>();
        for (String ten : danhSach) {
            mapVietTat.put(ten, vietTat(ten));
        }
        for (String vt : vietTatList) {
            List<String> ketQua = new ArrayList<>();
            for (String ten : danhSach) {
                String vtTen = mapVietTat.get(ten);
                if (khop(vt, vtTen)) {
                    ketQua.add(ten);
                }
            }
            Comparator<String> cmp = new Comparator<String>() {
                @Override
                public int compare(String a, String b) {
                    return compareName(a, b);
                }
            };
            Collections.sort(ketQua, cmp);
            for (String s : ketQua) {
                System.out.println(s);
            }
        }
    }
}
