/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.util.Scanner;

/**
 *
 * @author lamtr
 */
class ThiSinh{
    private String id, name;
    private double toan, li, hoa;

    public ThiSinh(String id, String name, double toan, double li, double hoa) {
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
    
    public double diemuutien(){
        String kv = id.substring(0, 3);
        if(kv.equals("KV1")) return 0.5;
        else if(kv.equals("KV2")) return 1.0;
        else return 2.5;
    }
    
    public double tinhdiem(){
        return toan * 2 + li + hoa;
    }
    
    public String xettuyen(){
        if(this.tinhdiem() + this.diemuutien() >= 24) return "TRUNG TUYEN";
        else return "TRUOT";
    }
}

public class J04013_BaiToanTuyenSinh {
    public static String formatout(double test){
        if(test == (long)test) return String.format("%d", (long)test);
        else return String.format("%.1f", test);
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String id = sc.nextLine(),
               name = sc.nextLine();
        double toan = sc.nextDouble(),
               li = sc.nextDouble(),
               hoa = sc.nextDouble();
        ThiSinh ts = new ThiSinh(id, name, toan, li, hoa);
        System.out.println(ts.getId() + " " + ts.getName() + " " + formatout(ts.diemuutien()) + " " +
                            formatout(ts.tinhdiem()) + " " + ts.xettuyen());
    }
}
