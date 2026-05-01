/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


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

public class J06003_QuanLyBaiTapNhom_1 {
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
        sc.nextLine();
        String[] b = new String[m];
        for(int i=0;i<m;i++){
            b[i] = sc.nextLine();
        }
        int q = sc.nextInt();
        while(q--  > 0){
            int team = sc.nextInt();
            System.out.printf("DANH SACH NHOM %d:\n", team);
            for(int i=0;i<n;i++){
                if(team == a[i].getStt()){
                    System.out.printf("%s %s %s\n", a[i].getId(), a[i].getName(), a[i].getPhone());
                }
            }
            System.out.println("Bai tap dang ky: " + b[team - 1]);
        }
    }
}
