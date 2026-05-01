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
    private String id, name;
    private double tb;
    public int rank;

    public SV(String id, String name, double tb, int rank) {
        this.id = id;
        this.name = name;
        this.tb = tb;
        this.rank = rank;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getTb() {
        return tb;
    }
    
    public String xeploai(){
        if(tb < 5.0) return "Yeu";
        else if(tb < 7.0) return "Trung Binh";
        else if(tb < 9.0) return "Kha";
        else return "Gioi";
    }
}

public class J05054_XepHangHocSinh {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        SV[] a = new SV[n];
        for(int i=0;i<n;i++){
            sc.nextLine();
            String id = String.format("HS%02d", i + 1),
                   name = sc.nextLine();
            double tb = sc.nextDouble();
            int rank = 1;
            a[i] = new SV(id, name, tb, rank);
        }
        Arrays.sort(a, Comparator.comparing((SV p) -> p.getTb()).reversed());
        for(int i=1;i<n;i++){
            if(a[i].getTb() == a[i - 1].getTb()) a[i].rank = a[i - 1].rank;
            else a[i].rank = i + 1;
        }
        Arrays.sort(a, Comparator.comparing((SV p) -> p.getId()));
        for(int i=0;i<n;i++){
            System.out.printf("%s %s %.1f %s %d\n", a[i].getId(), a[i].getName(), a[i].getTb(), a[i].xeploai(), a[i].rank);
        }
    }
}
