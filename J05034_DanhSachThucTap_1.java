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
class Intern{
    private int stt;
    private String id, name, classname, email, inc;

    public Intern(int stt, String id, String name, String classname, String email, String inc) {
        this.stt = stt;
        this.id = id;
        this.name = name;
        this.classname = classname;
        this.email = email;
        this.inc = inc;
    }

    public int getStt() {
        return stt;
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

    public String getInc() {
        return inc;
    }
}

public class J05034_DanhSachThucTap_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        Intern[] a = new Intern[n];
        for(int i=0;i<n;i++){
            int stt = i + 1;
            String id = sc.nextLine(),
                   name = sc.nextLine(),
                   classname = sc.nextLine(),
                   email = sc.nextLine(),
                   inc = sc.nextLine();
            a[i] = new Intern(stt, id, name, classname, email, inc);
        }
        Arrays.sort(a, Comparator.comparing((Intern p) -> p.getName()));
        int q = sc.nextInt();
        sc.nextLine();
        while(q-- > 0){
            String check = sc.nextLine();
            for(int i=0;i<n;i++){
                if(check.equals(a[i].getInc())){
                    System.out.printf("%d %s %s %s %s %s\n", a[i].getStt(), a[i].getId(), a[i].getName(),
                                                a[i].getClassname(), a[i].getEmail(), a[i].getInc());
                }
            }
        }
    }
}
