/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

/**
 *
 * @author lamtr
 */
class KH{
    private String id, name, roomid, start, end;

    public KH(String id, String name, String roomid, String start, String end) {
        this.id = id;
        this.name = name;
        this.roomid = roomid;
        this.start = start;
        this.end = end;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getRoomid() {
        return roomid;
    }

    public String getStart() {
        return start;
    }

    public String getEnd() {
        return end;
    }
    
    public long songay(){
        DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate d1 = LocalDate.parse(start, f);
        LocalDate d2 = LocalDate.parse(end, f);
        long day = ChronoUnit.DAYS.between(d1, d2);
        return day;
    }
}

public class J07046_DanhSachLuuTru {
    public static void main(String[] args) throws FileNotFoundException {
        File f = new File("KHACH.in");
        Scanner sc = new Scanner(f);
        int n = Integer.parseInt(sc.nextLine());
        KH[] a = new KH[n];
        for(int i=0;i<n;i++){
            String id = String.format("KH%02d", i + 1),
                   name = sc.nextLine(),
                   roomid = sc.nextLine(),
                   start = sc.nextLine(),
                   end = sc.nextLine();
            a[i] = new KH(id, name, roomid, start, end);
        }
        Arrays.sort(a, Comparator.comparing((KH p) -> p.songay()).reversed());
        for(int i=0;i<n;i++){
            System.out.printf("%s %s %s %d\n", a[i].getId(), a[i].getName(), a[i].getRoomid(), a[i].songay());
        }
    }
}
