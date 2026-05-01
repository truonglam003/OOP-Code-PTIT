
import java.io.FileNotFoundException;
import java.time.Duration;
import java.time.LocalTime;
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
class Phone{
    private int id;
    private String name;
    private int price;

    public Phone(int id, String name, int price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }
}

class ThueBao{
    private String num, area, start, end;
    private int price;

    public ThueBao(String num, String area, String start, String end, int price) {
        this.num = num;
        this.area = area;
        this.start = start;
        this.end = end;
        this.price = price;
    }

    public String getNum() {
        return num;
    }

    public String getArea() {
        return area;
    }

    public String getStart() {
        return start;
    }

    public String getEnd() {
        return end;
    }

    public int getPrice() {
        return price;
    }
    
    public int phutgoi(){
        String[] tmp1 = start.split(":");
        String[] tmp2 = end.split(":");
        LocalTime st = LocalTime.of(Integer.parseInt(tmp1[0]), Integer.parseInt(tmp1[1]));
        LocalTime en = LocalTime.of(Integer.parseInt(tmp2[0]), Integer.parseInt(tmp2[1]));
        int times = (int) Duration.between(st, en).toMinutes();
        if(area.equals("Noi mang")) return (int) Math.ceil((double)times / 3);
        else return times;
    }
    
    public int cuoc(){
        return price * this.phutgoi();
    }
}

public class J05072_TinhCuocDienThoaiCoDinh_2 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        Phone[] ph = new Phone[n];
        for(int i=0;i<n;i++){
            int id = Integer.parseInt(sc.nextLine());
            String name = sc.nextLine();
            int price = Integer.parseInt(sc.nextLine());
            ph[i] = new Phone(id, name, price);
        }
        int m = Integer.parseInt(sc.nextLine());
        ThueBao[] tb = new ThueBao[m];
        for(int i=0;i<m;i++){
            String[] tmp = sc.nextLine().split("\\s+");
            String num = tmp[0],
                   area = "",
                   start = tmp[1],
                   end = tmp[2];
            int price = 0;
            if(!num.startsWith("0")){
                area = "Noi mang";
                price = 800;
            }
            else{
                int checkid = Integer.parseInt(num.substring(1, 3));
                for(int j=0;j<n;j++){
                    if(checkid == ph[j].getId()){
                        area = ph[j].getName();
                        price = ph[j].getPrice();
                    }
                }
            }
            tb[i] = new ThueBao(num, area, start, end, price);
        }
        Arrays.sort(tb, Comparator.comparing((ThueBao p) -> p.cuoc()).reversed());
        for(int i=0;i<m;i++){
            System.out.printf("%s %s %d %d\n", tb[i].getNum(), tb[i].getArea(), tb[i].phutgoi(), tb[i].cuoc());
        }
    }
}
