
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
class MatHang{
    private String id, name, type;

    public MatHang(String id, String name, String type) {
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

class TT{
    private String id, name, type;
    private int slnhap, dongianhap, slxuat;

    public TT(String id, String name, String type, int slnhap, int dongianhap, int slxuat) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.slnhap = slnhap;
        this.dongianhap = dongianhap;
        this.slxuat = slxuat;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public String getId() {
        return id;
    }

    public int getSlnhap() {
        return slnhap;
    }

    public int getDongianhap() {
        return dongianhap;
    }

    public int getSlxuat() {
        return slxuat;
    }
    
    public int tongnhap(){
        return slnhap * dongianhap;
    }
    
    public int tongxuat(){
        if(type.equals("A")) return dongianhap * slxuat + dongianhap * slxuat * 8 / 100;
        else if(type.equals("B")) return dongianhap * slxuat + dongianhap * slxuat * 5 / 100;
        else if(type.equals("C")) return dongianhap * slxuat + dongianhap * slxuat * 2 / 100;
        else return dongianhap * slxuat;
    }
}

public class J05076_NhapXuatHang {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(System.in);
        int n1 = Integer.parseInt(sc.nextLine());
        MatHang[] mh = new MatHang[n1];
        for(int i=0;i<n1;i++){
            String id = sc.nextLine(),
                   name = sc.nextLine(),
                   type = sc.nextLine();
            mh[i] = new MatHang(id, name, type);
        }
        int n2 = Integer.parseInt(sc.nextLine());
        TT[] tt = new TT[n2];
        for(int i=0;i<n2;i++){
            String[] tmp = sc.nextLine().split("\\s+");
            String id = tmp[0],
                   name = "",
                   type = "";
            for(int j=0;j<n1;j++){
                if(id.equals(mh[j].getId())){
                    name = mh[j].getName();
                    type = mh[j].getType();
                }
            }
            int slnhap = Integer.parseInt(tmp[1]),
                dongianhap = Integer.parseInt(tmp[2]),
                slxuat = Integer.parseInt(tmp[3]);
            tt[i] = new TT(id, name, type, slnhap, dongianhap, slxuat);
        }
        for(int i=0;i<n2;i++){
            System.out.printf("%s %s %d %d\n", tt[i].getId(), tt[i].getName(), tt[i].tongnhap(), tt[i].tongxuat());
        }
    }
}
