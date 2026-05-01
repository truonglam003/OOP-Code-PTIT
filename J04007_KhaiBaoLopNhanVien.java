/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.util.Scanner;

/**
 *
 * @author lamtr
 */
class NhanVien{
    private String name, gender, birth, address, id, date;
    
    public NhanVien(String name, String gender, String birth, String address, String id, String date){
        this.name = name;
        this.gender = gender;
        this.birth = birth;
        this.address = address;
        this.id = id;
        this.date = date;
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

    public String getId() {
        return id;
    }

    public String getDate() {
        return date;
    }
}

public class J04007_KhaiBaoLopNhanVien {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine(),
               gender = sc.nextLine(),
               birth = sc.nextLine(),
               address = sc.nextLine(),
               id = sc.nextLine(),
               date = sc.nextLine();
        NhanVien nv = new NhanVien(name, gender, birth, address, id, date);
        System.out.printf("00001 %s %s %s %s %s %s\n", nv.getName(), nv.getGender(), nv.getBirth(), 
                                                       nv.getAddress(), nv.getId(), nv.getDate());
    }
}
