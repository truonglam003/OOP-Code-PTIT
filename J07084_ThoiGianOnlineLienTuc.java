/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.io.File;
import java.io.FileNotFoundException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

/**
 *
 * @author lamtr
 */
class sv{
    private String name, start, end;

    public sv(String name, String start, String end) {
        this.name = name;
        this.start = start;
        this.end = end;
    }

    public String getName() {
        return name;
    }

    public String getStart() {
        return start;
    }

    public String getEnd() {
        return end;
    }
    public int onlinetimes(){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        LocalDateTime newstart = LocalDateTime.parse(start, formatter);
        LocalDateTime newend = LocalDateTime.parse(end, formatter);
        return (int) Duration.between(newstart, newend).toMinutes();
    }
}

public class J07084_ThoiGianOnlineLienTuc {
    public static void main(String[] args) throws FileNotFoundException {
        File f = new File("ONLINE.in");
        Scanner sc = new Scanner(f);
        int n = Integer.parseInt(sc.nextLine());
        sv[] a = new sv[n];
        for(int i=0;i<n;i++){
            String name = sc.nextLine(),
                   start = sc.nextLine(),
                   end = sc.nextLine();
            a[i] = new sv(name, start, end);
        }
        Arrays.sort(a, Comparator.comparing((sv p) -> p.onlinetimes()).reversed());
        for(int i=0;i<n;i++){
            System.out.printf("%s %s\n", a[i].getName(), a[i].onlinetimes());
        }
    }
}
