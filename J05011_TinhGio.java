/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

/**
 *
 * @author lamtr
 */
class Game{
    private String id, name, st, en;

    public Game(String id, String name, String st, String en) {
        this.id = id;
        this.name = name;
        this.st = st;
        this.en = en;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSt() {
        return st;
    }

    public String getEn() {
        return en;
    }
    
    public long tongtg(){
        String[] tmpst = st.split(":");
        String[] tmpen = en.split(":");
        LocalTime start = LocalTime.of(Integer.parseInt(tmpst[0]), Integer.parseInt(tmpst[1]));
        LocalTime end = LocalTime.of(Integer.parseInt(tmpen[0]), Integer.parseInt(tmpen[1]));
        return ChronoUnit.MINUTES.between(start, end);
    }
    
    public String formatTime(){
        int h = (int) this.tongtg() / 60;
        int m = (int) this.tongtg() % 60;
        return String.format("%d gio %d phut", h, m);
    }
}

public class J05011_TinhGio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        Game[] a = new Game[n];
        for(int i=0;i<n;i++){
            String id = sc.nextLine(),
                   name = sc.nextLine(),
                   st = sc.nextLine(),
                   en = sc.nextLine();
            a[i] = new Game(id, name, st, en);
        }
        Arrays.sort(a, Comparator.comparing((Game p) -> p.tongtg()).reversed());
        for(int i=0;i<n;i++){
            System.out.printf("%s %s %s\n", a[i].getId(), a[i].getName(), a[i].formatTime());
        }
    }
}
