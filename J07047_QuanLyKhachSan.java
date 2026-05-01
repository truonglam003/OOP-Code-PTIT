
import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author lamtr
 */
class Phong{
    private String id, name;
    private double dongia, phucvu;

    public Phong(String id, String name, double dongia, double phucvu) {
        this.id = id;
        this.name = name;
        this.dongia = dongia;
        this.phucvu = phucvu;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getDongia() {
        return dongia;
    }

    public double getPhucvu() {
        return phucvu;
    }
}

class KH{
    private String id, name, room, start, end;
    private double dongia, phucvu;

    public KH(String id, String name, String room, String start, String end, double dongia, double phucvu) {
        this.id = id;
        this.name = name;
        this.room = room;
        this.start = start;
        this.end = end;
        this.dongia = dongia;
        this.phucvu = phucvu;
    }

    public double getDongia() {
        return dongia;
    }

    public double getPhucvu() {
        return phucvu;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getRoom() {
        return room;
    }

    public String getStart() {
        return start;
    }

    public String getEnd() {
        return end;
    }
    
    public int songay(){
        String[] tmp = start.split("/");
        String[] tmp2 = end.split("/");
        LocalDate st = LocalDate.of(Integer.parseInt(tmp[2]), Integer.parseInt(tmp[1]), Integer.parseInt(tmp[0]));
        LocalDate en = LocalDate.of(Integer.parseInt(tmp2[2]), Integer.parseInt(tmp2[1]), Integer.parseInt(tmp2[0]));
        int day = (int) ChronoUnit.DAYS.between(st, en);
        if(day == 0) return 1;
        else return day;
    }
    
    public double tong(){
        return dongia * this.songay() + dongia * this.songay() * phucvu;
    }
    
    public double giamgia(){
        if(this.songay() < 10) return 0;
        else if(this.songay() < 20) return 0.02;
        else if(this.songay() < 30) return 0.04;
        else return 0.06;
    }
}

public class J07047_QuanLyKhachSan {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("DATA.in"));
        int n1 = Integer.parseInt(sc.nextLine());
        Phong[] ph = new Phong[n1];
        for(int i=0;i<n1;i++){
            String[] tmp = sc.nextLine().split("\\s+");
            ph[i] = new Phong(tmp[0], tmp[1], Double.parseDouble(tmp[2]), Double.parseDouble(tmp[3]));
        }
        int n2 = Integer.parseInt(sc.nextLine());
        KH[] kh = new KH[n2];
        for(int i=0;i<n2;i++){
            String id = String.format("KH%02d", i + 1),
                   name = sc.nextLine(),
                   room = sc.nextLine(),
                   start = sc.nextLine(),
                   end = sc.nextLine();
            double dongia = 0, phucvu = 0;
            for(int j=0;j<n1;j++){
                if(room.substring(2, 3).equals(ph[j].getId())){
                    dongia = ph[j].getDongia();
                    phucvu = ph[j].getPhucvu();
                }
            }
            kh[i] = new KH(id, name, room, start, end, dongia, phucvu);
        }
        Arrays.sort(kh, Comparator.comparing((KH p) -> p.songay()).reversed());
        for(int i=0;i<n2;i++){
            System.out.printf("%s %s %s %d %.2f\n", kh[i].getId(), kh[i].getName(), kh[i].getRoom(), kh[i].songay(), kh[i].tong() - kh[i].tong() * kh[i].giamgia());
        }
    }
}
