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
class btn{
    private String id, name, phone;
    private int stt;

    public btn(String id, String name, String phone, int stt) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.stt = stt;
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

    public int getStt() {
        return stt;
    }
}

public class J06004_QuanLyBaiTapNhom_2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(),
            m = sc.nextInt();
        btn[] a = new btn[n];
        for(int i=0;i<n;i++){
            sc.nextLine();
            String id = sc.nextLine(),
                   name = sc.nextLine(),
                   phone = sc.nextLine();
            int stt = sc.nextInt();
            a[i] = new btn(id, name, phone, stt);
        }
        Arrays.sort(a, Comparator.comparing((btn p) -> p.getId()));
        sc.nextLine();
        String[] b = new String[m];
        for(int i=0;i<m;i++){
            b[i] = sc.nextLine();
        }
        for(int i=0;i<n;i++){
            System.out.printf("%s %s %s %d %s\n", a[i].getId(), a[i].getName(), a[i].getPhone(), a[i].getStt(), b[a[i].getStt() - 1]);
        }
    }
}
