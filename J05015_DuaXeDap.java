
import java.io.FileNotFoundException;
import java.time.Duration;
import java.time.LocalTime;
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
class XeDap{
    private String name, dv, tg;

    public XeDap(String name, String dv, String tg) {
        this.name = name;
        this.dv = dv;
        this.tg = tg;
    }

    public String getName() {
        return name;
    }

    public String getDv() {
        return dv;
    }

    public String getTg() {
        return tg;
    }
    
    public String getID(){
        String[] tmp = dv.split("\\s+");
        String id = "";
        for(int i=0;i<tmp.length;i++){
            id += tmp[i].substring(0, 1);
        }
        String[] ntmp = name.split("\\s+");
        for(int i=0;i<ntmp.length;i++){
            id += ntmp[i].substring(0, 1);
        }
        return id;
    }
    
    public LocalTime time() {
        String[] t = tg.split(":");
        return LocalTime.of(Integer.parseInt(t[0]), Integer.parseInt(t[1]));
    }

    
    public int vantoc(){
        LocalTime start = LocalTime.of(6, 0);
        LocalTime end = this.time();
        long minutes = Duration.between(start, end).toMinutes();
        double hours = minutes / 60.0;
        return (int)Math.round(120 / hours);
    }
}

public class J05015_DuaXeDap {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        XeDap[] a = new XeDap[n];
        for(int i=0;i<n;i++){
            String name = sc.nextLine(),
                   dv = sc.nextLine(),
                   tg = sc.nextLine();
            a[i] = new XeDap(name, dv, tg);
        }
        Arrays.sort(a, Comparator.comparing((XeDap p) -> p.time()));
        for(int i=0;i<n;i++){
            System.out.printf("%s %s %s %d Km/h\n", a[i].getID(), a[i].getName(), a[i].getDv(), a[i].vantoc());
        }
    }
}
