/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.Scanner;

/**
 *
 * @author lamtr
 */
class vdv{
    private int stt;
    private String id, name, date, timestart, timeend;
    private int rank;

    public vdv(int stt, String id, String name, String date, String timestart, String timeend, int rank) {
        this.stt = stt;
        this.id = id;
        this.name = name;
        this.date = date;
        this.timestart = timestart;
        this.timeend = timeend;
        this.rank = rank;
    }

    public int getStt() {
        return stt;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDate() {
        return date;
    }

    public String getTimestart() {
        return timestart;
    }

    public String getTimeend() {
        return timeend;
    }

    public int getRank() {
        return rank;
    }

    public void setRank(int rank) {
        this.rank = rank;
    }
    
    public long timebetween(){
        LocalTime start = LocalTime.parse(timestart);
        LocalTime end = LocalTime.parse(timeend);
        Duration timeans = Duration.between(start, end);
        return timeans.getSeconds();
    }
    
    public long tuoi(){
        DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate start = LocalDate.parse(date, f);
        LocalDate end = LocalDate.parse("01/01/2022", f);
        Period diff = Period.between(start, end);
        return diff.getYears();
    }
    
    public long uutien(){
        if(this.tuoi() < 18) return 0;
        else if(this.tuoi() < 25) return 1;
        else if(this.tuoi() <= 32) return 2;
        else return 3;
    }
}

public class J05055_XepHangVanDongVien_1 {
    
    public static String realtime(long times){
        long hour = times / 3600;
        long minute = (times % 3600) / 60;
        long second = times % 60;
        return String.format("%02d:%02d:%02d", hour, minute, second);
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        vdv[] a = new vdv[n];
        for(int i=0;i<n;i++){
            int stt = i;
            String id = String.format("VDV%02d", i + 1),
                   name = sc.nextLine(),
                   date = sc.nextLine(),
                   timestart = sc.nextLine(),
                   timeend = sc.nextLine();
            int rank = 1;
            a[i] = new vdv(stt, id, name, date, timestart, timeend, rank);
        }
        Arrays.sort(a, Comparator.comparingLong((vdv p) -> p.timebetween() - p.uutien()));
        for(int i=1;i<n;i++){
            if(a[i].timebetween() - a[i].uutien() == a[i - 1].timebetween() - a[i - 1].uutien()){
                a[i].setRank(a[i - 1].getRank());
            }
            else a[i].setRank(i + 1);
        }
        Arrays.sort(a, Comparator.comparingLong((vdv p) -> p.getStt()));
        for(int i=0;i<n;i++){
            System.out.printf("%s %s %s %s %s %d\n", a[i].getId(), a[i].getName(), realtime(a[i].timebetween()), realtime(a[i].uutien()), realtime(a[i].timebetween() - a[i].uutien()), a[i].getRank());
        }
    }
    
}
