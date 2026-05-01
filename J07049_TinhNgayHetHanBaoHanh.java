/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

/**
 *
 * @author lamtr
 */
class SanPham{
    private String id, name;
    private int giaban, baohanh;

    public SanPham(String id, String name, int giaban, int baohanh) {
        this.id = id;
        this.name = name;
        this.giaban = giaban;
        this.baohanh = baohanh;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getGiaban() {
        return giaban;
    }

    public int getBaohanh() {
        return baohanh;
    }
}

class KhachHang{
    private String id, name, address, spid;
    private int sl, thoihan;
    private String ngaymua;

    public KhachHang(String id, String name, String address, String spid, int sl, int thoihan, String ngaymua) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.spid = spid;
        this.sl = sl;
        this.thoihan = thoihan;
        this.ngaymua = ngaymua;
    }

    public int getThoihan() {
        return thoihan;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public String getSpid() {
        return spid;
    }

    public int getSl() {
        return sl;
    }

    public String getNgaymua() {
        return ngaymua;
    }
    
    public String hethan(){
        DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate start = LocalDate.parse(ngaymua, f);
        LocalDate ans = start.plusMonths(thoihan);
        return ans.format(f);
    }
}

public class J07049_TinhNgayHetHanBaoHanh {
    public static String hethanforsort(String date){
        String[] tmp = date.split("/");
        String newdate = tmp[2] + "/" + tmp[1] + "/" + tmp[0];
        return newdate;
    }
    
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("MUAHANG.in"));
        int n1 = Integer.parseInt(sc.nextLine());
        SanPham[] sp = new SanPham[n1];
        for(int i=0;i<n1;i++){
            String id = sc.nextLine(),
                   name = sc.nextLine();
            int giaban = Integer.parseInt(sc.nextLine()),
                baohanh = Integer.parseInt(sc.nextLine());
            sp[i] = new SanPham(id, name, giaban, baohanh);
        }
        int n2 = Integer.parseInt(sc.nextLine());
        KhachHang[] kh = new KhachHang[n2];
        for(int i=0;i<n2;i++){
            String id = String.format("KH%02d", i + 1),
                   name = sc.nextLine(),
                   address = sc.nextLine(),
                   spid = sc.nextLine();
            int sl = Integer.parseInt(sc.nextLine());
            int thoihan = 0;
            for(int j=0;j<n1;j++){
                if(spid.equals(sp[j].getId())) thoihan = sp[j].getBaohanh();
            }
            String ngaymua = sc.nextLine();
            kh[i] = new KhachHang(id, name, address, spid, sl, thoihan, ngaymua);
        }
        Arrays.sort(kh, Comparator.comparing((KhachHang p) -> hethanforsort(p.hethan()))
                            .thenComparing((KhachHang p) -> p.getId()));
        for(int i=0;i<n2;i++){
            for(int j=0;j<n1;j++){
                if(kh[i].getSpid().equals(sp[j].getId())){
                    System.out.printf("%s %s %s %s %d %s\n", kh[i].getId(), kh[i].getName(), kh[i].getAddress(), kh[i].getSpid(), kh[i].getSl() * sp[j].getGiaban(), kh[i].hethan());
                }
            }
        }
    }
}
