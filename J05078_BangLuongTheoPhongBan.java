/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.util.Scanner;

/**
 *
 * @author lamtr
 */
class PhongBan {
    private String id, name;

    public PhongBan(String id, String name) {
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

class NhanVien {
    private String id, name;
    private int salary;
    private String room;
    private int day;

    public NhanVien(String id, String name, int salary, String room, int day) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.room = room;
        this.day = day;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getSalary() {
        return salary;
    }

    public String getRoom() {
        return room;
    }

    public int getDay() {
        return day;
    }

    public int tinhluong() {
        int luong = 0;
        char c = id.charAt(0);
        int num = Integer.parseInt(id.substring(1, 3));
        if (c == 'A') {
            if (1 <= num && num <= 3) luong = salary * 10 * day;
            else if (4 <= num && num <= 8) luong = salary * 12 * day;
            else if (9 <= num && num <= 15) luong = salary * 14 * day;
            else luong = salary * 20 * day;
        } else if (c == 'B') {
            if (1 <= num && num <= 3) luong = salary * 10 * day;
            else if (4 <= num && num <= 8) luong = salary * 11 * day;
            else if (9 <= num && num <= 15) luong = salary * 13 * day;
            else luong = salary * 16 * day;
        } else if (c == 'C') {
            if (1 <= num && num <= 3) luong = salary * 9 * day;
            else if (4 <= num && num <= 8) luong = salary * 10 * day;
            else if (9 <= num && num <= 15) luong = salary * 12 * day;
            else luong = salary * 14 * day;
        } else {
            if (1 <= num && num <= 3) luong = salary * 8 * day;
            else if (4 <= num && num <= 8) luong = salary * 9 * day;
            else if (9 <= num && num <= 15) luong = salary * 11 * day;
            else luong = salary * 13 * day;
        }
        return luong;
    }
}

public class J05078_BangLuongTheoPhongBan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        PhongBan[] pb = new PhongBan[n];
        for (int i = 0; i < n; i++) {
            String[] tmp = sc.nextLine().split(" ", 2);
            pb[i] = new PhongBan(tmp[0], tmp[1]);
        }
        int m = Integer.parseInt(sc.nextLine());
        NhanVien[] nv = new NhanVien[m];
        for (int i = 0; i < m; i++) {
            String id = sc.nextLine();
            String name = sc.nextLine();
            int salary = Integer.parseInt(sc.nextLine()) * 1000;
            int day = Integer.parseInt(sc.nextLine());
            String roomID = id.substring(3, 5);
            String room = "";
            for (PhongBan x : pb) {
                if (roomID.equals(x.getId())) room = x.getName();
            }
            nv[i] = new NhanVien(id, name, salary, room, day);
        }
        String getpb = sc.nextLine();
        for(int i=0;i<n;i++){
            if(getpb.equals(pb[i].getId())) System.out.println("Bang luong phong " + pb[i].getName() + ":");
        }
        for(int i=0;i<m;i++){
            if(nv[i].getId().substring(3).equals(getpb)){
                System.out.printf("%s %s %d\n", nv[i].getId(), nv[i].getName(), nv[i].tinhluong());
            }
        }
    }
}
