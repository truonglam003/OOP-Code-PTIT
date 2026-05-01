/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import java.util.TreeSet;

/**
 *
 * @author lamtr
 */
class SV{
    private String id, name, classname, email;

    public SV(String id, String name, String classname, String email) {
        this.id = id;
        this.name = name;
        this.classname = classname;
        this.email = email;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getClassname() {
        return classname;
    }

    public String getEmail() {
        return email;
    }
}

class DN{
    private String id, name;
    private int num;

    public DN(String id, String name, int num) {
        this.id = id;
        this.name = name;
        this.num = num;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getNum() {
        return num;
    }
}

class TT{
    private String id, company;

    public TT(String id, String company) {
        this.id = id;
        this.company = company;
    }

    public String getId() {
        return id;
    }

    public String getCompany() {
        return company;
    }
}

public class J07038_DanhSachThucTap_3 {
    public static String formatName(String name){
        String[] tmp = name.trim().split("\\s+");
        String ans = "";
        for(int i=0;i<tmp.length;i++){
            ans += tmp[i].substring(0, 1).toUpperCase() + tmp[i].substring(1).toLowerCase() + " ";
        }
        return ans.trim();
    }
    
    public static void main(String[] args) throws IOException {
        Scanner scSV = new Scanner(new File("SINHVIEN.in"));
        Scanner scDN = new Scanner(new File("DN.in"));
        Scanner scTT = new Scanner(new File("THUCTAP.in"));
        int n1 = Integer.parseInt(scSV.nextLine());
        SV[] a1 = new SV[n1];
        for(int i=0;i<n1;i++){
            String id = scSV.nextLine(),
                   name = scSV.nextLine(),
                   classname = scSV.nextLine(),
                   email = scSV.nextLine();
            a1[i] = new SV(id, name, classname, email);
        }
        int n2 = Integer.parseInt(scDN.nextLine());
        DN[] a2 = new DN[n2];
        for(int i=0;i<n2;i++){
            String id = scDN.nextLine(),
                   name = scDN.nextLine();
            int num = Integer.parseInt(scDN.nextLine());
            a2[i] = new DN(id, name, num);
        }
        int n3 = Integer.parseInt(scTT.nextLine());
        TT[] a3 = new TT[n3];
        for(int i=0;i<n3;i++){
            String[] tmp = scTT.nextLine().split("\\s+");
            a3[i] = new TT(tmp[0], tmp[1]);
        }
        int q = Integer.parseInt(scTT.nextLine());
        while(q-- > 0){
            String test = scTT.nextLine();
            int maxDN = 0;
            for(int i=0;i<n2;i++){
                if(test.equals(a2[i].getId())){
                    System.out.println("DANH SACH THUC TAP TAI " + a2[i].getName() + ":");
                    maxDN = a2[i].getNum();
                }
            }
            TreeSet<String> dsSV = new TreeSet<>();
            for(int i=0;i<n3;i++){
                if(test.equals(a3[i].getCompany())){
                    dsSV.add(a3[i].getId());
                }
            }
            int cnt = 0;
            for(String msv : dsSV){
                for(int j=0;j<n1;j++){
                    if(msv.equals(a1[j].getId())){
                        System.out.printf("%s %s %s\n",
                            a1[j].getId(),
                            formatName(a1[j].getName()),
                            a1[j].getClassname());
                        break;
                    }
                }
                cnt++;
                if(cnt == maxDN) break;
            }
        }
    }
}
