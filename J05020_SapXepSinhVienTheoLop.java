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

public class J05020_SapXepSinhVienTheoLop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        SV[] a = new SV[n];
        for(int i=0;i<n;i++){
            String id = sc.nextLine(),
                   name = sc.nextLine(),
                   classname = sc.nextLine(),
                   email = sc.nextLine();
            a[i] = new SV(id, name, classname, email);
        }
        Arrays.sort(a, Comparator.comparing((SV p) -> p.getClassname())
                            .thenComparing((SV p) -> p.getId()));
        for(int i=0;i<n;i++){
            System.out.printf("%s %s %s %s\n", a[i].getId(), a[i].getName(), a[i].getClassname(), a[i].getEmail());
        }
    }
}
