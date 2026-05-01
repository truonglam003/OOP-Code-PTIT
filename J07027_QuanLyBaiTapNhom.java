
import java.io.File;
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
    private String id, name, phone;

    public SV(String id, String name, String phone) {
        this.id = id;
        this.name = name;
        this.phone = phone;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }
}

class BT{
    private String id, name;

    public BT(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}

class Nhom{
    private String id, name, phone, stt, btn;

    public Nhom(String id, String name, String phone, String stt, String btn) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.stt = stt;
        this.btn = btn;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getStt() {
        return stt;
    }

    public String getBtn() {
        return btn;
    }
}

public class J07027_QuanLyBaiTapNhom {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner scs = new Scanner(new File("SINHVIEN.in"));
        Scanner scb = new Scanner(new File("BAITAP.in"));
        Scanner scn = new Scanner(new File("NHOM.in"));
        int n1 = Integer.parseInt(scs.nextLine());
        SV[] sv = new SV[n1];
        for(int i=0;i<n1;i++){
            String id = scs.nextLine(),
                   name = scs.nextLine(),
                   phone = scs.nextLine();
            sv[i] = new SV(id, name, phone);
        }
        int n2 = Integer.parseInt(scb.nextLine());
        BT[] bt = new BT[n2];
        for(int i=0;i<n2;i++){
            String id = Integer.toString(i + 1),
                   name = scb.nextLine();
            bt[i] = new BT(id, name);
        }
        Nhom[] nh = new Nhom[n1];
        for(int i=0;i<n1;i++){
            String[] tmp = scn.nextLine().split("\\s+");
            String id = tmp[0],
                   name = "", phone = "",
                   stt = tmp[1],
                   btn = "";
            for(int j=0;j<n1;j++){
                if(id.equals(sv[j].getId())){
                    name = sv[j].getName();
                    phone = sv[j].getPhone();
                }
            }
            for(int j=0;j<n2;j++){
                if(stt.equals(bt[j].getId())){
                    btn = bt[j].getName();
                }
            }
            nh[i] = new Nhom(id, name, phone, stt, btn);
        }
        Arrays.sort(nh, Comparator.comparing((Nhom p) -> p.getId()));
        for(int i=0;i<n1;i++){
            System.out.printf("%s %s %s %s %s\n", nh[i].getId(), nh[i].getName(), nh[i].getPhone(), nh[i].getStt(), nh[i].getBtn());
        }
    }
}
