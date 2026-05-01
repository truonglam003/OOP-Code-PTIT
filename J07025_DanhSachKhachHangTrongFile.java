/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

/**
 *
 * @author lamtr
 */
class KH{
    private String id, name, gender, birth, address;

    public KH(String id, String name, String gender, String birth, String address) {
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.birth = birth;
        this.address = address;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getGender() {
        return gender;
    }

    public String getBirth() {
        return birth;
    }

    public String getAddress() {
        return address;
    }
    
    public String formatName(){
        String[] tmp = name.trim().split("\\s+");
        String ans = "";
        for(int i=0;i<tmp.length;i++){
            ans += tmp[i].substring(0, 1).toUpperCase() + tmp[i].substring(1).toLowerCase() + " ";
        }
        return ans.trim();
    }
    
    public String formatDate(){
        String[] tmp = birth.split("/");
        String ans = "";
        if(tmp[0].length() == 1) tmp[0] = '0' + tmp[0];
        if(tmp[1].length() == 1) tmp[1] = '0' + tmp[1];
        ans += tmp[0] + "/" + tmp[1] + "/" + tmp[2];
        return ans;
    }
    
    public String USDate(){
        String[] tmp = birth.split("/");
        String ans = "";
        if(tmp[0].length() == 1) tmp[0] = '0' + tmp[0];
        if(tmp[1].length() == 1) tmp[1] = '0' + tmp[1];
        ans += tmp[2] + "/" + tmp[1] + "/" + tmp[0];
        return ans;
    }
}

public class J07025_DanhSachKhachHangTrongFile {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(new File("KHACHHANG.in"));
        int n = Integer.parseInt(sc.nextLine());
        KH[] a = new KH[n];
        for(int i=0;i<n;i++){
            String id = String.format("KH%03d", i + 1),
                   name = sc.nextLine(),
                   gender = sc.nextLine(),
                   birth = sc.nextLine(),
                   address = sc.nextLine();
            a[i] = new KH(id, name, gender, birth, address);
        }
        Arrays.sort(a, Comparator.comparing((KH p) -> p.USDate()));
        for(int i=0;i<n;i++){
            System.out.println(a[i].getId() + " " + a[i].formatName() + " " + a[i].getGender() + " " + a[i].getAddress() + " " + a[i].formatDate());
        }
    }
}
