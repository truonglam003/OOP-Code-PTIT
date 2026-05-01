/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

/**
 *
 * @author lamtr
 */
class phong{
    private String id, name, enter, out;
    private int roomnum, bonus;

    public phong(String id, String name, int roomnum, String enter, String out, int bonus) {
        this.id = id;
        this.name = name;
        this.roomnum = roomnum;
        this.enter = enter;
        this.out = out;
        this.bonus = bonus;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEnter() {
        return enter;
    }

    public String getOut() {
        return out;
    }

    public int getRoomnum() {
        return roomnum;
    }

    public int getBonus() {
        return bonus;
    }
    
    public String formatName(){
        String[] a = name.split("\\s+");
        String newname = "";
        for(int i=0;i<a.length;i++){
            newname += a[i].substring(0,1).toUpperCase() + a[i].substring(1).toLowerCase() + " ";
        }
        return newname.trim();
    }
    
    public int roomPrice(){
        int ans = roomnum / 100;
        if(ans == 1) return 25;
        else if(ans == 2) return 34;
        else if(ans == 3) return 50;
        else return 80;
    }
    
    public int songay(){
        String[] newenter = enter.split("/");
        String[] newout = out.split("/");
        LocalDate start = LocalDate.of(Integer.parseInt(newenter[2]), Integer.parseInt(newenter[1]), Integer.parseInt(newenter[0]));
        LocalDate end = LocalDate.of(Integer.parseInt(newout[2]), Integer.parseInt(newout[1]), Integer.parseInt(newout[0]));
        return (int) ChronoUnit.DAYS.between(start, end);
    }
}

public class J07051_TinhTienPhong {
    public static void main(String[] args) throws FileNotFoundException {
        File f = new File("KHACHHANG.in");
        Scanner sc = new Scanner(f);
        int n = Integer.parseInt(sc.nextLine());
        phong[] a = new phong[n];
        for(int i=0;i<n;i++){
            String id = String.format("KH%02d", i + 1),
                   name = sc.nextLine(),
                   enter = sc.nextLine(),
                   out = sc.nextLine();
            int roomnum = Integer.parseInt(sc.nextLine()),
                bonus = Integer.parseInt(sc.nextLine());
            a[i] = new phong(id, name, roomnum, enter, out, bonus);
        }
        Arrays.sort(a, Comparator.comparing((phong p) -> p.roomPrice() * p.songay() + p.getBonus()).reversed());

        for(int i=0;i<n;i++){
            System.out.printf("%s %s %d %d %d\n", a[i].getId(), a[i].formatName(), a[i].getRoomnum(),
                                        a[i].songay(), a[i].roomPrice() * a[i].songay() + a[i].getBonus());
        }
    }
}
