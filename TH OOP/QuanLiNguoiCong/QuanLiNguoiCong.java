/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.quanlinguoicong;

import java.util.Scanner;

/**
 *
 * @author lamtr
 */
class NguoiCong{
    public static int i = 1;
    private String id, name;
    private int namsinh;
    private double hsl;
    private String dienthoai;

    public NguoiCong() {
    }

    public static int getI() {
        return i;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getNamsinh() {
        return namsinh;
    }

    public double getHsl() {
        return hsl;
    }

    public String getDienthoai() {
        return dienthoai;
    }
    
    public int getTuoi(){
        return 2024 - namsinh;
    }
    
    public double getLuong(){
        return hsl * 10000;
    }
    
    public void input(Scanner sc){
        id = String.format("E%03d", i++);
        name = sc.nextLine();
        namsinh = sc.nextInt();
        hsl = sc.nextDouble();
        sc.nextLine();
        dienthoai = sc.nextLine();
    }
}

class QLNC{
    private NguoiCong[] ans;

    public QLNC(NguoiCong[] ans) {
        this.ans = ans;
    }

    public NguoiCong[] getAns() {
        return ans;
    }
    
    public void out(){
        for(int i=0;i<ans.length;i++){
            System.out.printf("%s %s %d %s %.1f\n", ans[i].getId(), ans[i].getName(), ans[i].getTuoi(), ans[i].getDienthoai(), ans[i].getLuong());
        }
    }
}

public class QuanLiNguoiCong {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = Integer.parseInt(in.nextLine());
        NguoiCong[] nn=new NguoiCong[n];
        for (int i = 0; i < n; i++) {
            nn[i] = new NguoiCong();
            nn[i].input(in);
        }
        QLNC q=new QLNC(nn);
        q.out();
    }
}
