
import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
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
class NhaNghi{
    private String id, name, room, nhan, tra;
    private int dv;

    public NhaNghi(String id, String name, String room, String nhan, String tra, int dv) {
        this.id = id;
        this.name = name;
        this.room = room;
        this.nhan = nhan;
        this.tra = tra;
        this.dv = dv;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getRoom() {
        return room;
    }

    public String getNhan() {
        return nhan;
    }

    public String getTra() {
        return tra;
    }

    public int getDv() {
        return dv;
    }
    
    public int songay(){
        String[] stmp = nhan.split("/");
        LocalDate start = LocalDate.of(Integer.parseInt(stmp[2]), Integer.parseInt(stmp[1]), Integer.parseInt(stmp[0]));
        String[] etmp = tra.split("/");
        LocalDate end = LocalDate.of(Integer.parseInt(etmp[2]), Integer.parseInt(etmp[1]), Integer.parseInt(etmp[0]));
        return (int) ChronoUnit.DAYS.between(start, end) + 1;
    }
    
    public int tong(){
        if(room.substring(0, 1).equals("1")) return 25 * this.songay() + dv;
        else if(room.substring(0, 1).equals("2")) return 34 * this.songay() + dv;
        else if(room.substring(0, 1).equals("3")) return 50 * this.songay() + dv;
        else return 80 * this.songay() + dv;
    }
}

public class J05016_HoaDonKhachSan {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        NhaNghi[] a = new NhaNghi[n];
        for(int i=0;i<n;i++){
            String id = String.format("KH%02d", i + 1),
                   name = sc.nextLine(),
                   room = sc.nextLine(),
                   nhan = sc.nextLine(),
                   tra = sc.nextLine();
            int dv = Integer.parseInt(sc.nextLine());
            a[i] = new NhaNghi(id, name, room, nhan, tra, dv);
        }
        Arrays.sort(a, Comparator.comparing((NhaNghi p) -> p.tong()).reversed());
        for(int i=0;i<n;i++){
            System.out.printf("%s %s %s %d %d\n", a[i].getId(), a[i].getName(), a[i].getRoom(), a[i].songay(), a[i].tong());
        }
    }
}
