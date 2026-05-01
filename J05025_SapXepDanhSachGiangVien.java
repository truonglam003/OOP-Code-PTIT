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
class GV{
    private String id, name, job;

    public GV(String id, String name, String job) {
        this.id = id;
        this.name = name;
        this.job = job;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getJob() {
        return job;
    }
    
    public String outjob(){
        String[] a = job.split("\\s+");
        String newjob = "";
        for(int i=0;i<a.length;i++){
            newjob += Character.toString(a[i].charAt(0)).toUpperCase();
        }
        return newjob;
    }
    
    public String getLastName(){
        String[] a = name.split("\\s+");
        return a[a.length - 1];
    }
}

public class J05025_SapXepDanhSachGiangVien {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        GV[] a = new GV[n];
        sc.nextLine();
        for(int i=0;i<n;i++){
            String id = String.format("GV%02d", i + 1),
                   name = sc.nextLine(),
                   job = sc.nextLine();
            a[i] = new GV(id, name, job);
        }
        Arrays.sort(a, Comparator.comparing((GV p) -> p.getLastName())
                            .thenComparing((GV p) -> p.getId()));
        for(int i=0;i<n;i++){
            System.out.printf("%s %s %s\n", a[i].getId(), a[i].getName(), a[i].outjob());
        }
    }
}
