/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bai1;

import java.util.Scanner;

/**
 *
 * @author lamtr
 */

interface ISach{
    public double getGiaBan();
}

class Sach{
    public static int i = 1;
    protected String ma, ten, nxb;
    protected double gia;

    public Sach() {
    }

    public String getMa() {
        return ma;
    }

    public String getTen() {
        return ten;
    }

    public String getNxb() {
        return nxb;
    }

    public double getGia() {
        return gia;
    }
}

class SachGiaoKhoa extends Sach implements ISach{
    protected int lop;

    public SachGiaoKhoa() {
    }

    public int getLop() {
        return lop;
    }
    
    public void nhap(Scanner sc){
        ten = sc.nextLine();
        nxb = sc.nextLine();
        gia = Double.parseDouble(sc.nextLine());
        lop = Integer.parseInt(sc.nextLine());
        String[] tmp = nxb.trim().split("\\s+");
        String newxb = "";
        for(int i=0;i<tmp.length;i++) newxb += tmp[i].substring(0, 1).toUpperCase();
        ma = String.format("%s%03d", newxb, i++);
    }
    
    @Override
    public double getGiaBan(){
        double newgia = gia;
        if(lop >= 1 && lop <= 5) newgia = gia - gia * 0.2;
        else if(lop >= 6 && lop <= 9) newgia = gia - gia * 0.1;
        return (double)Math.round(newgia);
    }

    @Override
    public String toString() {
        return String.format("%s %s %s %d %d", ma, ten, nxb, lop, (int)this.getGiaBan());
    }
}

public class Bai1 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Sach s = new SachGiaoKhoa();
        ((SachGiaoKhoa) s).nhap(in);
        System.out.println(s);
        ((SachGiaoKhoa) s).nhap(in);
        System.out.println(s);
    }
    
}

/*
tin hoc
co so
11000
4
ngu van
giao duc
19000
6
*/
