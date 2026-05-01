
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
    private String id, name;

    public Mon(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}

class GV{
    private String id, name;

    public GV(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}

class Lop{
    private String idgv, idmon, name;
    private double gio;

    public Lop(String idgv, String idmon, String name, double gio) {
        this.idgv = idgv;
        this.idmon = idmon;
        this.name = name;
        this.gio = gio;
    }

    public String getIdgv() {
        return idgv;
    }

    public String getIdmon() {
        return idmon;
    }

    public String getName() {
        return name;
    }

    public double getGio() {
        return gio;
    }
}

public class J06007_BangTinhGioChuan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1 = Integer.parseInt(sc.nextLine());
        Mon[] mon = new Mon[n1];
        for(int i=0;i<n1;i++){
            String[] tmp = sc.nextLine().split("\\s+");
            String sub = "";
            for(int j=1;j<tmp.length;j++){
                sub += tmp[j] + " ";
            }
            mon[i] = new Mon(tmp[0], sub.trim());
        }
        int n2 = Integer.parseInt(sc.nextLine());
        GV[] gv = new GV[n2];
        for(int i=0;i<n2;i++){
            String[] tmp = sc.nextLine().split("\\s+");
            String name = "";
            for(int j=1;j<tmp.length;j++){
                name += tmp[j] + " ";
            }
            gv[i] = new GV(tmp[0], name.trim());
        }
        double[] sum = new double[n2];
        int n3 = Integer.parseInt(sc.nextLine());
        for (int i = 0; i < n3; i++) {
            String[] tmp = sc.nextLine().split("\\s+");
            String idgv = tmp[0];
            double gio = Double.parseDouble(tmp[2]);
            for (int j = 0; j < n2; j++) {
                if (gv[j].getId().equals(idgv)) {
                    sum[j] += gio;
                    break;
                }
            }
        }
        for (int i = 0; i < n2; i++) {
            System.out.printf("%s %.2f\n", gv[i].getName(), sum[i]);
        }
    }
}
