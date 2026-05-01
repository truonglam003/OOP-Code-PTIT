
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
    private String id, name, type;

    public Mon(String id, String name, String type) {
        this.id = id;
        this.name = name;
        this.type = type;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }
}

class CA{
    private String id, ngay, gio, room;

    public CA(String id, String ngay, String gio, String room) {
        this.id = id;
        this.ngay = ngay;
        this.gio = gio;
        this.room = room;
    }

    public String getRoom() {
        return room;
    }

    public String getNgay() {
        return ngay;
    }

    public String getGio() {
        return gio;
    }

    public String getId() {
        return id;
    }
}

class Lich{
    private String idca, idmon, ngay, gio, room, sub, group, stu;

    public Lich(String idca, String idmon, String ngay, String gio, String room, String sub, String group, String stu) {
        this.idca = idca;
        this.idmon = idmon;
        this.ngay = ngay;
        this.gio = gio;
        this.room = room;
        this.sub = sub;
        this.group = group;
        this.stu = stu;
    }

    public String getGroup() {
        return group;
    }

    public String getStu() {
        return stu;
    }

    public String getNgay() {
        return ngay;
    }
    
    public String getIdca() {
        return idca;
    }

    public String getIdmon() {
        return idmon;
    }

    public String getGio() {
        return gio;
    }

    public String getRoom() {
        return room;
    }

    public String getSub() {
        return sub;
    }
    
    public String reverseDate(){
        String[] tmp = ngay.split("/");
        String newd = tmp[2] + "/" + tmp[1] + "/" + tmp[0];
        return newd;
    }
}

public class J07060_SapXepLichThi {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner scm = new Scanner(new File("MONTHI.in"));
        Scanner scc = new Scanner(new File("CATHI.in"));
        Scanner scl = new Scanner(new File("LICHTHI.in"));
        int n1 = Integer.parseInt(scm.nextLine());
        Mon[] mon = new Mon[n1];
        for(int i=0;i<n1;i++){
            String id = scm.nextLine(),
                   name = scm.nextLine(),
                   type = scm.nextLine();
            mon[i] = new Mon(id, name, type);
        }
        int n2 = Integer.parseInt(scc.nextLine());
        CA[] ca = new CA[n2];
        for(int i=0;i<n2;i++){
            String id = String.format("C%03d", i + 1),
                   ngay = scc.nextLine(),
                   gio = scc.nextLine(),
                   room = scc.nextLine();
            ca[i] = new CA(id, ngay, gio, room);
        }
        int n3 = Integer.parseInt(scl.nextLine());
        Lich[] l = new Lich[n3];
        for(int i=0;i<n3;i++){
            String[] tmp = scl.nextLine().split("\\s+");
            String idca = tmp[0],
                   idmon = tmp[1],
                   ngay = "", gio = "", room = "", sub = "",
                   group = tmp[2], stu = tmp[3];
            for(int j=0;j<n1;j++){
                if(idmon.equals(mon[j].getId())){
                    sub = mon[j].getName();
                }
            }
            for(int j=0;j<n2;j++){
                if(idca.equals(ca[j].getId())){
                    ngay = ca[j].getNgay();
                    gio = ca[j].getGio();
                    room = ca[j].getRoom();
                }
            }
            l[i] = new Lich(idca, idmon, ngay, gio, room, sub, group, stu);
        }
        Arrays.sort(l, Comparator.comparing((Lich p) -> p.reverseDate())
                            .thenComparing((Lich p) -> p.getGio())
                            .thenComparing((Lich p) -> p.getIdca()));
        for(int i=0;i<n2;i++){
            System.out.printf("%s %s %s %s %s %s\n", l[i].getNgay(), l[i].getGio(), l[i].getRoom(), l[i].getSub(), l[i].getGroup(), l[i].getStu());
        }
    }
}
