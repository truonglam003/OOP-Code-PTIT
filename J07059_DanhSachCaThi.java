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
class CaThi{
    private String id, date, hour, roomid;

    public CaThi(String id, String date, String hour, String roomid) {
        this.id = id;
        this.date = date;
        this.hour = hour;
        this.roomid = roomid;
    }

    public String getId() {
        return id;
    }

    public String getDate() {
        return date;
    }

    public String getHour() {
        return hour;
    }

    public String getRoomid() {
        return roomid;
    }
    
    public String formatDate(){
        String[] a = date.split("/");
        String newdate = a[2] + "/" + a[1] + "/" + a[0];
        return newdate;
    }
}

public class J07059_DanhSachCaThi {
    public static void main(String[] args) throws FileNotFoundException {
        File f = new File("CATHI.in");
        Scanner sc = new Scanner(f);
        int n = Integer.parseInt(sc.nextLine());
        CaThi[] a = new CaThi[n];
        for(int i=0;i<n;i++){
            String id = String.format("C%03d", i + 1),
                   date = sc.nextLine(),
                   hour = sc.nextLine(),
                   roomid = sc.nextLine();
            a[i] = new CaThi(id, date, hour, roomid);
        }
        Arrays.sort(a, Comparator.comparing((CaThi p) -> p.formatDate())
                            .thenComparing((CaThi p) -> p.getHour())
                            .thenComparing((CaThi p) -> p.getId())
        );
        for(int i=0;i<n;i++){
            System.out.printf("%s %s %s %s\n", a[i].getId(), a[i].getDate(), a[i].getHour(), a[i].getRoomid());
        }
    }
}
