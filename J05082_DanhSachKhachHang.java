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
        String newname = "";
        for(int i=0;i<tmp.length;i++){
            newname += tmp[i].substring(0, 1).toUpperCase() + tmp[i].substring(1).toLowerCase() + " ";
        }
        return newname.trim();
    }
    
    public String formatDate(){
        String[] tmp = birth.split("/");
        String newbirth = "";
        if(tmp[0].length() == 1) newbirth += "0" + tmp[0];
        else newbirth += tmp[0];
        newbirth += "/";
        if(tmp[1].length() == 1) newbirth += "0" + tmp[1];
        else newbirth += tmp[1];
        newbirth += "/";
        newbirth += tmp[2];
        return newbirth;
    }
    
    public String getDate(){
        String[] tmp = this.formatDate().split("/");
        String newdate = "";
        newdate += tmp[2] + "/" + tmp[1] + "/" + tmp[0];
        return newdate;
    }
}

public class J05082_DanhSachKhachHang {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        KH[] a = new KH[n];
        for(int i=0;i<n;i++){
            String id = String.format("KH%03d", i + 1),
                   name = sc.nextLine(),
                   gender = sc.nextLine(),
                   birth = sc.nextLine(),
                   address = sc.nextLine();
            a[i] = new KH(id, name, gender, birth, address);
        }
        Arrays.sort(a, Comparator.comparing((KH p) -> p.getDate()));
        for(int i=0;i<n;i++){
            System.out.printf("%s %s %s %s %s\n", a[i].getId(), a[i].formatName(), a[i].getGender(), a[i].getAddress(), a[i].formatDate());
        }
    }
}
