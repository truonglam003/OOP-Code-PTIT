
import java.io.File;
import java.io.FileNotFoundException;
import java.text.DecimalFormat;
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
class SV{
    private String id, name, classname, email;

    public SV(String id, String name, String classname, String email) {
        this.id = id;
        this.name = name;
        this.classname = classname;
        this.email = email;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getClassname() {
        return classname;
    }

    public String getEmail() {
        return email;
    }
}

class Mon{
    private String id, name;
    private int tinchi;

    public Mon(String id, String name, int tinchi) {
        this.id = id;
        this.name = name;
        this.tinchi = tinchi;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getTinchi() {
        return tinchi;
    }
}

class Score{
    private String idsv, name, classname, subject, idmon;
    private double diem;

    public Score(String idsv, String name, String classname, String subject, String idmon, double diem) {
        this.idsv = idsv;
        this.name = name;
        this.classname = classname;
        this.subject = subject;
        this.idmon = idmon;
        this.diem = diem;
    }

    public String getSubject() {
        return subject;
    }

    public String getIdsv() {
        return idsv;
    }

    public String getName() {
        return name;
    }

    public String getClassname() {
        return classname;
    }

    public String getIdmon() {
        return idmon;
    }

    public double getDiem() {
        return diem;
    }
    
    public String formatName(){
        String[] tmp = name.trim().split("\\s+");
        String newn = "";
        for(int i=0;i<tmp.length;i++){
            newn += tmp[i].substring(0, 1).toUpperCase() + tmp[i].substring(1).toLowerCase() + " ";
        }
        return newn.trim();
    }
}

public class J07036_BangDiemTheoLop {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner scs = new Scanner(new File("SINHVIEN.in"));
        Scanner scm = new Scanner(new File("MONHOC.in"));
        Scanner scb = new Scanner(new File("BANGDIEM.in"));
        int n1 = Integer.parseInt(scs.nextLine());
        SV[] sv = new SV[n1];
        for(int i = 0; i < n1; i++){
            String id = scs.nextLine(),
                   name = scs.nextLine(),
                   classname = scs.nextLine(),
                   email = scs.nextLine();
            sv[i] = new SV(id, name, classname, email);
        }
        int n2 = Integer.parseInt(scm.nextLine());
        Mon[] mon = new Mon[n2];
        for(int i = 0; i < n2; i++){
            String id = scm.nextLine(),
                   name = scm.nextLine();
            int tinchi = Integer.parseInt(scm.nextLine());
            mon[i] = new Mon(id, name, tinchi);
        }
        int n3 = Integer.parseInt(scb.nextLine());
        Score[] sc = new Score[n3];
        for(int i = 0; i < n3; i++){
            String[] tmp = scb.nextLine().split("\\s+");
            String idsv = tmp[0],
                   name = "",
                   classname = "",
                   subject = "",
                   idmon = tmp[1];
            double diem = Double.parseDouble(tmp[2]);
            for(int j=0;j<n1;j++){
                if(idsv.equals(sv[j].getId())){
                    name = sv[j].getName();
                    classname = sv[j].getClassname();
                }
            }
            for(int j=0;j<n2;j++){
                if(idmon.equals(mon[j].getId())){
                    subject = mon[j].getName();
                }
            }
            sc[i] = new Score(idsv, name, classname, subject, idmon, diem);
        }
        Arrays.sort(sc, Comparator.comparing((Score p) -> p.getIdmon())
                            .thenComparing((Score p) -> p.getIdsv()));
        int q = Integer.parseInt(scb.nextLine());
        DecimalFormat df = new DecimalFormat("0.#");
        while(q-- > 0){
            String checkid = scb.nextLine();
            System.out.println("BANG DIEM lop " + checkid + ":");
            for(int i=0;i<n3;i++){
                if(checkid.equals(sc[i].getClassname())){
                    System.out.printf("%s %s %s %s ", sc[i].getIdsv(), sc[i].formatName(), sc[i].getIdmon(), sc[i].getSubject());
                    System.out.println(df.format(sc[i].getDiem()));
                }
            }
        }
    }
}
