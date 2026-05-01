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
class NhanVien{
    private String id, name, gender, birth, address, tax, contractdate;

    public NhanVien(String id, String name, String gender, String birth, String address, String tax, String contractdate) {
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.birth = birth;
        this.address = address;
        this.tax = tax;
        this.contractdate = contractdate;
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

    public String getTax() {
        return tax;
    }

    public String getContractdate() {
        return contractdate;
    }
    
    public int getYear(){
        String[] a = birth.split("/");
        return Integer.parseInt(a[2]);
    }
    
    public int getMonth(){
        String[] a = birth.split("/");
        return Integer.parseInt(a[1]);
    }
    
    public int getDay(){
        String[] a = birth.split("/");
        return Integer.parseInt(a[0]);
    }
}

public class J05007_SapXepDanhSachDoiTuongNhanVien {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        NhanVien[] a = new NhanVien[n];
        for(int i=0;i<n;i++){
            String id = String.format("%05d", i + 1),
                   name = sc.nextLine(),
                   gender = sc.nextLine(),
                   birth = sc.nextLine(),
                   address = sc.nextLine(),
                   tax = sc.nextLine(),
                   contractdate = sc.nextLine();
            a[i] = new NhanVien(id, name, gender, birth, address, tax, contractdate);
        }
        Arrays.sort(a, Comparator.comparingInt((NhanVien p) -> p.getYear())
                            .thenComparingInt((NhanVien p) -> p.getMonth())
                            .thenComparingInt((NhanVien p) -> p.getDay()));
        for(int i=0;i<n;i++){
            System.out.printf("%s %s %s %s %s %s %s\n", a[i].getId(), a[i].getName(), a[i].getGender(),
                            a[i].getBirth(), a[i].getAddress(), a[i].getTax(), a[i].getContractdate());
        }
    }
}
