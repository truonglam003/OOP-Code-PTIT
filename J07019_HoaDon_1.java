
import java.io.File;
import java.io.FileNotFoundException;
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

public class J07019_HoaDon_1 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner scl = new Scanner(new File("DATA1.in"));
        Scanner sch = new Scanner(new File("DATA2.in"));
        int n = Integer.parseInt(scl.nextLine());
        Clothes[] cl = new Clothes[n];
        for(int i=0;i<n;i++){
            String id = scl.nextLine(),
                   name = scl.nextLine();
            long type1 = Long.parseLong(scl.nextLine()),
                 type2 = Long.parseLong(scl.nextLine());
            cl[i] = new Clothes(id, name, type1, type2);
        }
        int m = Integer.parseInt(sch.nextLine());
        HoaDon[] hd = new HoaDon[m];
        for(int i=0;i<m;i++){
            String[] tmp = sch.nextLine().split("\\s+");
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
        for(int i=0;i<m;i++){
            System.out.printf("%s %s %d %d\n", hd[i].getId(), hd[i].getName(), hd[i].giamgia(), hd[i].thanhtien() - hd[i].giamgia());
        }
    }
}
