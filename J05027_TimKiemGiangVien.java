/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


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
}

public class J05027_TimKiemGiangVien {
    public static String outjob(String s){
        String[] a = s.split("\\s+");
        String newjob = "";
        for(int i=0;i<a.length;i++){
            newjob += Character.toString(a[i].charAt(0)).toUpperCase();
        }
        return newjob;
    }
    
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
        int q = sc.nextInt();
        sc.nextLine();
        while(q-- > 0){
            String keyword = sc.nextLine();
            System.out.printf("DANH SACH GIANG VIEN THEO TU KHOA %s:\n", keyword);
            for(int i=0;i<n;i++){
                if(a[i].getName().toLowerCase().contains(keyword.toLowerCase())){
                    System.out.printf("%s %s %s\n", a[i].getId(), a[i].getName(), outjob(a[i].getJob()));
                }
            }
        }
    }
}
