
import java.io.File;
import java.io.FileNotFoundException;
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
class Mon{
    private String id, name, tinchi;

    public Mon(String id, String name, String tinchi) {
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

    public String getTinchi() {
        return tinchi;
    }
}

class Lich{
    private String teacherid, id, name;
    private int thu, kip;
    private String teacher, room;

    public Lich(String teacherid, String id, String name, int thu, int kip, String teacher, String room) {
        this.teacherid = teacherid;
        this.id = id;
        this.name = name;
        this.thu = thu;
        this.kip = kip;
        this.teacher = teacher;
        this.room = room;
    }

    public String getTeacherid() {
        return teacherid;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getThu() {
        return thu;
    }

    public int getKip() {
        return kip;
    }

    public String getTeacher() {
        return teacher;
    }

    public String getRoom() {
        return room;
    }
}

public class J07075_LichGiangDayTheoGiangVien {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner scm = new Scanner(new File("MONHOC.in"));
        Scanner scl = new Scanner(new File("LICHGD.in"));
        int n1 = Integer.parseInt(scm.nextLine());
        Mon[] mon = new Mon[n1];
        for(int i=0;i<n1;i++){
            String id = scm.nextLine(),
                   name = scm.nextLine(),
                   tinchi = scm.nextLine();
            mon[i] = new Mon(id, name, tinchi);
        }
        int n2 = Integer.parseInt(scl.nextLine());
        Lich[] lich = new Lich[n2];
        for(int i=0;i<n2;i++){
            String teacherid = String.format("HP%03d", i + 1),
                   id = scl.nextLine(),
                   name = "";
            int thu = Integer.parseInt(scl.nextLine()),
                kip = Integer.parseInt(scl.nextLine());
            String teacher = scl.nextLine(),
                   room = scl.nextLine();
            for(int j=0;j<n1;j++){
                if(id.equals(mon[j].getId())) name = mon[j].getName();
            }
            lich[i] = new Lich(teacherid, id, name, thu, kip, teacher, room);
        }
        Arrays.sort(lich, Comparator.comparingInt((Lich p) -> p.getThu())
                                .thenComparingInt((Lich p) -> p.getKip())
                                .thenComparing((Lich p) -> p.getTeacher()));
        String teacher = scl.nextLine();
        System.out.println("LICH GIANG DAY GIANG VIEN " + teacher + ":");
        for(int i=0;i<n2;i++){
            if(teacher.equals(lich[i].getTeacher())){
                System.out.printf("%s %s %d %d %s\n", lich[i].getTeacherid(), lich[i].getName(), lich[i].getThu(), lich[i].getKip(), lich[i].getRoom());
            }
        }
    }
}
