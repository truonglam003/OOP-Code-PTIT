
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
class Clothes{
    private String id, name;
    private long type1, type2;

    public Clothes(String id, String name, long type1, long type2) {
        this.id = id;
        this.name = name;
        this.type1 = type1;
        this.type2 = type2;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public long getType1() {
        return type1;
    }

    public long getType2() {
        return type2;
    }
}

class HoaDon{
    private String id, name;
    private long type1, type2, sl;

    public HoaDon(String id, String name, long type1, long type2, long sl) {
        this.id = id;
        this.name = name;
        this.type1 = type1;
        this.type2 = type2;
        this.sl = sl;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public long getType() {
        if(id.substring(2, 3).equals("1")) return type1;
        else return type2;
    }
    
    public long getSl() {
        return sl;
    }
    
    public long thanhtien(){
        return this.getType() * sl;
    }
    
    public long giamgia(){
        if(sl >= 150) return this.thanhtien() * 50 / 100;
        else if(sl >= 100) return this.thanhtien() * 30 / 100;
        else if(sl >= 50) return this.thanhtien() * 15 / 100;
        else return 0;
    }
}

public class J06002_SapXepHoaDonBanQuanAo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        Clothes[] cl = new Clothes[n];
        for(int i=0;i<n;i++){
            String id = sc.nextLine(),
                   name = sc.nextLine();
            long type1 = Long.parseLong(sc.nextLine()),
                 type2 = Long.parseLong(sc.nextLine());
            cl[i] = new Clothes(id, name, type1, type2);
        }
        int m = Integer.parseInt(sc.nextLine());
        HoaDon[] hd = new HoaDon[m];
        for(int i=0;i<m;i++){
            String[] tmp = sc.nextLine().split("\\s+");
            String id = String.format("%s-%03d", tmp[0], i + 1),
                   name = "";
            long type1 = 0,
                 type2 = 0,
                 sl = Long.parseLong(tmp[1]);
            for(int j=0;j<n;j++){
                if(id.substring(0, 2).equals(cl[j].getId())){
                    name = cl[j].getName();
                    type1 = cl[j].getType1();
                    type2 = cl[j].getType2();
                }
            }
            hd[i] = new HoaDon(id, name, type1, type2, sl);
        }
        Arrays.sort(hd, Comparator.comparing((HoaDon p) -> p.thanhtien() - p.giamgia()).reversed());
        for(int i=0;i<m;i++){
            System.out.printf("%s %s %d %d\n", hd[i].getId(), hd[i].getName(), hd[i].giamgia(), hd[i].thanhtien() - hd[i].giamgia());
        }
    }
}
