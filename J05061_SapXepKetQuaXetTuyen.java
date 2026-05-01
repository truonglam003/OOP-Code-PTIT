/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

/**
 *
 * @author lamtr
 */
class Person{
    private String id, name, birth;
    private double lt, th;

    public Person(String id, String name, String birth, double lt, double th) {
        this.id = id;
        this.name = name;
        this.birth = birth;
        this.lt = lt;
        this.th = th;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getBirth() {
        return birth;
    }

    public double getLt() {
        return lt;
    }

    public double getTh() {
        return th;
    }
    
    public int tuoi(){
        String[] a = birth.split("/");
        return 2021 - Integer.parseInt(a[2]);
    }
    
    public double thuong(){
        if(lt >= 8 && th >= 8) return 1;
        else if(lt >= 7.5 && th >= 7.5) return 0.5;
        else return 0;
    }
    
    public int diemTB(){
        double ans = (lt + th) / 2 + this.thuong();
        if(ans > 10) return 10;
        else return (int)Math.round(ans);
    }
    
    public String xeploai(){
        if(this.diemTB() < 5) return "Truot";
        else if(this.diemTB() <= 6) return "Trung binh";
        else if(this.diemTB() == 7) return "Kha";
        else if(this.diemTB() == 8) return "Gioi";
        else return "Xuat sac";
    }
}

public class J05061_SapXepKetQuaXetTuyen {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Person[] a = new Person[n];
        for(int i=0;i<n;i++){
            sc.nextLine();
            String id = String.format("PH%02d", i + 1),
                   name = sc.nextLine(),
                   birth = sc.nextLine();
            double lt = sc.nextDouble(),
                   th = sc.nextDouble();
            a[i] = new Person(id, name, birth, lt, th);
        }
        Arrays.sort(a, Comparator.comparing((Person p) -> p.diemTB()).reversed()
                            .thenComparing((Person p) -> p.getId()));
        for(int i=0;i<n;i++){
            System.out.printf("%s %s %d %d %s\n", a[i].getId(), a[i].getName(), a[i].tuoi(), a[i].diemTB(), a[i].xeploai());
        }
    }
}
