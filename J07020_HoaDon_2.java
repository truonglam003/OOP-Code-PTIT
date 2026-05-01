
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author lamtr
 */
class KhachHang{
    private String id, name, gender, birth, address;

    public KhachHang(String id, String name, String gender, String birth, String address) {
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.birth = birth;
        this.address = address;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getGender() {
        return gender;
    }

    public String getBirth() {
        return birth;
    }

    public String getAddress() {
        return address;
    }
}

class MatHang{
    private String id, name, dvt;
    private long mua, ban;

    public MatHang(String id, String name, String dvt, long mua, long ban) {
        this.id = id;
        this.name = name;
        this.dvt = dvt;
        this.mua = mua;
        this.ban = ban;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDvt() {
        return dvt;
    }

    public long getMua() {
        return mua;
    }

    public long getBan() {
        return ban;
    }
}

class HoaDon{
    private String id, idkh, idmh, khname, address, mhname, dvt;
    private long mua, ban, sl;

    public HoaDon(String id, String idkh, String idmh, String khname, String address, String mhname, String dvt, long mua, long ban, long sl) {
        this.id = id;
        this.idkh = idkh;
        this.idmh = idmh;
        this.khname = khname;
        this.address = address;
        this.mhname = mhname;
        this.dvt = dvt;
        this.mua = mua;
        this.ban = ban;
        this.sl = sl;
    }

    public String getIdkh() {
        return idkh;
    }

    public String getIdmh() {
        return idmh;
    }

    public String getId() {
        return id;
    }

    public String getKhname() {
        return khname;
    }

    public String getAddress() {
        return address;
    }

    public String getMhname() {
        return mhname;
    }

    public String getDvt() {
        return dvt;
    }

    public long getMua() {
        return mua;
    }

    public long getBan() {
        return ban;
    }

    public long getSl() {
        return sl;
    }
}

public class J07020_HoaDon_2 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sckh = new Scanner(new File("KH.in"));
        Scanner scmh = new Scanner(new File("MH.in"));
        Scanner schd = new Scanner(new File("HD.in"));
        int n1 = Integer.parseInt(sckh.nextLine());
        KhachHang[] kh = new KhachHang[n1];
        for(int i=0;i<n1;i++){
            String id = String.format("KH%03d", i + 1),
                   name = sckh.nextLine(),
                   gender = sckh.nextLine(),
                   birth = sckh.nextLine(),
                   address = sckh.nextLine();
            kh[i] = new KhachHang(id, name, gender, birth, address);
        }
        int n2 = Integer.parseInt(scmh.nextLine());
        MatHang[] mh = new MatHang[n2];
        for(int i=0;i<n2;i++){
            String id = String.format("MH%03d", i + 1),
                   name = scmh.nextLine(),
                   dvt = scmh.nextLine();
            long mua = Long.parseLong(scmh.nextLine()),
                 ban = Long.parseLong(scmh.nextLine());
            mh[i] = new MatHang(id, name, dvt, mua, ban);
        }
        int n3 = Integer.parseInt(schd.nextLine());
        HoaDon[] hd = new HoaDon[n3];
        for(int i=0;i<n3;i++){
            String[] tmp = schd.nextLine().split("\\s+");
            String id = String.format("HD%03d", i + 1),
                   idkh = tmp[0], idmh = tmp[1],
                   khname = "", address = "", mhname = "", dvt = "";
            long mua = 0, ban = 0,
                 sl = Long.parseLong(tmp[2]);
            for(int j=0;j<n1;j++){
                if(idkh.equals(kh[j].getId())){
                    khname = kh[j].getName();
                    address = kh[j].getAddress();
                }
            }
            for(int j=0;j<n2;j++){
                if(idmh.equals(mh[j].getId())){
                    mhname = mh[j].getName();
                    dvt = mh[j].getDvt();
                    mua = mh[j].getMua();
                    ban = mh[j].getBan();
                }
            }
            hd[i] = new HoaDon(id, idkh, idmh, khname, address, mhname, dvt, mua, ban, sl);
        }
        for(int i=0;i<n3;i++){
            System.out.printf("%s %s %s %s %s %d %d %d %d\n", hd[i].getId(), hd[i].getKhname(), hd[i].getAddress(), hd[i].getMhname(), hd[i].getDvt(), hd[i].getMua(), hd[i].getBan(), hd[i].getSl(), hd[i].getSl() * hd[i].getBan());
        }
    }
}
