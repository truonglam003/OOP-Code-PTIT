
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
class ThiSinh{
    private String id, name;
    private double toan, li, hoa;

    public ThiSinh(String id, String name, double toan, double li, double hoa) {
        this.id = id;
        this.name = name;
        this.toan = toan;
        this.li = li;
        this.hoa = hoa;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getToan() {
        return toan;
    }

    public double getLi() {
        return li;
    }

    public double getHoa() {
        return hoa;
    }
    
    public double uutien(){
        if(id.substring(0, 3).equals("KV1")) return 0.5;
        else if(id.substring(0, 3).equals("KV2")) return 1.0;
        else return 2.5;
    }
    
    public double tong(){
        return toan * 2 + li + hoa + this.uutien();
    }
}

public class J05059_XacDinhDanhSachTrungTuyen {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        ThiSinh[] a = new ThiSinh[n];
        for(int i=0;i<n;i++){
            String id = sc.nextLine(),
                   name = sc.nextLine();
            double toan = Double.parseDouble(sc.nextLine()),
                   li = Double.parseDouble(sc.nextLine()),
                   hoa = Double.parseDouble(sc.nextLine());
            a[i] = new ThiSinh(id, name, toan, li, hoa);
        }
        Arrays.sort(a, Comparator.comparingDouble((ThiSinh p) -> p.tong()).reversed());
        int take = Integer.parseInt(sc.nextLine());
        double chuan = a[take - 1].tong();
        DecimalFormat df = new DecimalFormat("0.#");
        System.out.printf("%.1f\n", chuan);
        for(int i=0;i<n;i++){
            System.out.printf("%s %s ", a[i].getId(), a[i].getName());
            System.out.print(df.format(a[i].uutien()) + " " + df.format(a[i].tong()) + " ");
            if(a[i].tong() >= chuan){
                System.out.println("TRUNG TUYEN");
            }
            else{
                System.out.println("TRUOT");
            }
        }
    }
}
