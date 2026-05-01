/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.util.Scanner;

/**
 *
 * @author lamtr
 */
class TS{
    private String id, name;
    private double toan, li, hoa;

    public TS(String id, String name, double toan, double li, double hoa) {
        this.id = id;
        this.name = name;
        this.toan = toan;
        this.li = li;
        this.hoa = hoa;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getToan() {
        return toan;
    }

    public double getLi() {
        return li;
    }

    public double getHoa() {
        return hoa;
    }
    
    public double uutien(){
        if(id.substring(0, 3).equals("KV1")) return 0.5;
        else if(id.substring(0, 3).equals("KV2")) return 1.0;
        else return 2.5;
    }
    
    public String inuutien(){
        int tmp = (int)this.uutien();
        if((double)tmp == this.uutien()) return String.format("%.0f", this.uutien());
        else return String.format("%.1f", this.uutien());
    }
    
    public String tong(){
        double ans = toan * 2 + li + hoa;
        int tmp = (int)ans;
        if((double)tmp == ans) return String.format("%.0f", ans);
        else return String.format("%.1f", ans);
    }
    
    public String xeploai(){
        double ans = toan * 2 + li + hoa + this.uutien();
        if(ans < 24) return "TRUOT";
        else return "TRUNG TUYEN";
    }
}

public class J05057_BangDiemTuyenSinh {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        TS[] a = new TS[n];
        for(int i=0;i<n;i++){
            sc.nextLine();
            String id = sc.nextLine(),
                   name = sc.nextLine();
            double toan = sc.nextDouble(),
                   li = sc.nextDouble(),
                   hoa = sc.nextDouble();
            a[i] = new TS(id, name, toan, li, hoa);
        }
        for(int i=0;i<n;i++){
            System.out.printf("%s %s %s %s %s\n", a[i].getId(), a[i].getName(), a[i].inuutien(), a[i].tong(), a[i].xeploai());
        }
    }
}
