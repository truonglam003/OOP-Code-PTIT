
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author lamtr
 */
class SV{
    private int id;
    private String name;
    private double tbc;
    private int rl, rank;

    public SV(int id, String name, double tbc, int rl, int rank) {
        this.id = id;
        this.name = name;
        this.tbc = tbc;
        this.rl = rl;
        this.rank = rank;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getTbc() {
        return tbc;
    }

    public int getRl() {
        return rl;
    }

    public int getRank() {
        return rank;
    }

    public void setRank(int rank) {
        this.rank = rank;
    }
    
    public String hocbong(){
        if(tbc >= 3.6 && rl >= 90) return "XUATSAC";
        if(tbc >= 3.2 && rl >= 80) return "GIOI";
        if(tbc >= 2.5 && rl >= 70) return "KHA";
        return "KHONG";
    }
}

public class J05062_HocBongSinhVien {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String[] tmp = sc.nextLine().split("\\s+");
        int n = Integer.parseInt(tmp[0]),
            m = Integer.parseInt(tmp[1]);
        SV[] a = new SV[n];
        for(int i=0;i<n;i++){
            int id = i + 1;
            String name = sc.nextLine();
            String[] res = sc.nextLine().split("\\s+");
            double tbc = Double.parseDouble(res[0]);
            int rl = Integer.parseInt(res[1]);
            a[i] = new SV(id, name, tbc, rl, 1);
        }
        Arrays.sort(a, Comparator.comparingDouble((SV p) -> p.getTbc())
                            .thenComparingInt((SV p) -> p.getRl()).reversed());
        for(int i=1;i<n;i++){
            if(a[i].getTbc() == a[i - 1].getTbc()) a[i].setRank(a[i - 1].getRank());
            else a[i].setRank(i + 1);
        }
        Arrays.sort(a, Comparator.comparing((SV p) -> p.getId()));
        for(int i=0;i<n;i++){
            System.out.printf("%s: ", a[i].getName());
            if(a[i].getRank() <= m){
                System.out.printf("%s\n", a[i].hocbong());
            }
            else System.out.println("KHONG");
        }
    }
}
