/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bai5;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

/**
 *
 * @author lamtr
 */
class Bus{
    private String id, ten, ngaydi;
    private int sohieutuyen, luot;
    private String kieungay;

    public Bus(String id, String ten, String ngaydi, int sohieutuyen, int luot, String kieungay) {
        this.id = id;
        this.ten = ten;
        this.ngaydi = ngaydi;
        this.sohieutuyen = sohieutuyen;
        this.luot = luot;
        this.kieungay = kieungay;
    }

    public String getId() {
        return id;
    }

    public String getTen() {
        return ten;
    }

    public String getNgaydi() {
        return ngaydi;
    }

    public int getSohieutuyen() {
        return sohieutuyen;
    }

    public int getLuot() {
        return luot;
    }

    public String getKieungay() {
        return kieungay;
    }
    
    public int doanhthu(){
        double price = luot;
        if(luot < 5) price *= 800;
        else if(luot <= 10) price *= 780;
        else price *= 750;
        if(kieungay.equals("nghi")) price = price + price * 0.1;
        else if(kieungay.equals("le")) price = price + price * 0.2;
        return (int)Math.round(price);
    }
    
    public int thang(){
        String[] tmp = ngaydi.split("/");
        return Integer.parseInt(tmp[1]);
    }
    
    public String formatDate(){
        String[] tmp = ngaydi.split("/");
        String newdate = tmp[2] + "/" + tmp[1] + "/" + tmp[0];
        return newdate;
    }
}

public class Bai5 {

    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        Bus[] a = new Bus[n];
        for(int i=0;i<n;i++){
            String ten = sc.nextLine(),
                   ngaydi = sc.nextLine();
            int sohieutuyen = sc.nextInt(),
                luot = sc.nextInt();
            sc.nextLine();
            String kieungay = sc.nextLine(),
                   ma = String.format("HN%d0%d", sohieutuyen, i + 1);
            a[i] = new Bus(ma, ten, ngaydi, sohieutuyen, luot, kieungay);
        }
        int month = sc.nextInt();
        int check = 0;
        Arrays.sort(a, Comparator.comparing((Bus p) -> p.formatDate()).reversed());
        for(int i=0;i<n;i++){
            if(month == a[i].thang()){
                check = 1;
                System.out.printf("%s %s %s %d %d %s %d\n", a[i].getId(), a[i].getTen(), a[i].getNgaydi(), a[i].getSohieutuyen(), a[i].getLuot(), a[i].getKieungay(), a[i].doanhthu());
                break;
            }
        }
        if(check == 0) System.out.println("khong co");
    }    
}
