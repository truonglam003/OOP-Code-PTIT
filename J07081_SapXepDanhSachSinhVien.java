/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.io.File;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

/**
 *
 * @author lamtr
 */
class sv{
    private String id, name, phone, email;

    public sv(String id, String name, String phone, String email) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.email = email;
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

    public String getEmail() {
        return email;
    }
    public String justName(){
        String[] a = name.trim().split("\\s+");
        String newname = a[a.length - 1];
        for(int i=0;i<a.length - 1;i++){
            newname += " " + a[i];
        }
        return newname;
    }
}

public class J07081_SapXepDanhSachSinhVien {
    public static void main(String[] args) throws FileNotFoundException {
        File f = new File("SINHVIEN.in");
        Scanner sc = new Scanner(f);
        int n = Integer.parseInt(sc.nextLine());
        sv[] a = new sv[n];
        for(int i=0;i<n;i++){
            String id = sc.nextLine(),
                   name = sc.nextLine(),
                   phone = sc.nextLine(),
                   email = sc.nextLine();
            a[i] = new sv(id, name, phone, email);
        }
        Arrays.sort(a, Comparator.comparing((sv p) -> p.justName())
                            .thenComparing((sv p) -> p.getId()));
        for(int i=0;i<n;i++){
            System.out.printf("%s %s %s %s\n", a[i].getId(), a[i].getName(), a[i].getPhone(), a[i].getEmail());
        }
    }
}
