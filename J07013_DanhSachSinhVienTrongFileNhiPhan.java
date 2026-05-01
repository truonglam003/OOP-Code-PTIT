/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

/**
 *
 * @author lamtr
 */
class SinhVien implements Serializable {
    private String ma, ten, lop;
    private Date ngaysinh;
    private float gpa;

    private static final SimpleDateFormat f1 = new SimpleDateFormat("dd/MM/yyyy");
    private static final SimpleDateFormat f2 = new SimpleDateFormat("dd/MM/yyyy");

    public SinhVien(int id, String ten, String lop, String ngaysinh, float gpa) {
        this.ma = String.format("B20DCCN%03d", id);
        this.ten = ten;
        this.lop = lop;
        this.gpa = gpa;
        this.ngaysinh = chuanHoaNgay(ngaysinh);
    }

    private Date chuanHoaNgay(String s) {
        try {
            s = s.replace("-", "/").replace(".", "/");
            return f1.parse(s);
        } catch (ParseException e) {
            return new Date();
        }
    }

    @Override
    public String toString() {
        return ma + " " + ten + " " + lop + " " + f2.format(ngaysinh) + " " + String.format("%.2f", gpa);
    }
}

public class J07013_DanhSachSinhVienTrongFileNhiPhan {
    public static void main(String[] args) throws Exception {
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("SV.in"));
        ArrayList<SinhVien> ds = (ArrayList<SinhVien>) ois.readObject();
        ois.close();

        for (SinhVien sv : ds) {
            System.out.println(sv);
        }
    }
}
