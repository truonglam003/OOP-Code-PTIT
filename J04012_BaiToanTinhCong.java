/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.util.Scanner;

/**
 *
 * @author lamtr
 */
class nv{
    private String id, name, job;
    private int salary, days;

    public nv(String id, String name, int salary, int days, String job) {
        this.id = id;
        this.name = name;
        this.job = job;
        this.salary = salary;
        this.days = days;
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

    public int getSalary() {
        return salary;
    }

    public int getDays() {
        return days;
    }
    
    public int bonus(){
        int calbonus = salary * days;
        if(days < 22) return 0;
        else if(days < 25) return (int)((double)calbonus * 0.1);
        else return (int)((double)calbonus * 0.2);
    }
    
    public int phucap(){
        if(job.equals("GD")) return 250000;
        else if(job.equals("PGD")) return 200000;
        else if(job.equals("TP")) return 180000;
        else return 150000;
    }
}

public class J04012_BaiToanTinhCong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String id = "NV01",
               name = sc.nextLine();
        int salary = sc.nextInt(),
            days = sc.nextInt();
        sc.nextLine();
        String job = sc.nextLine();
        nv a = new nv(id, name, salary, days, job);
        System.out.printf("%s %s %d %d %d %d\n", a.getId(), a.getName(), a.getSalary() * a.getDays(),
                            a.bonus(), a.phucap(), a.getSalary() * a.getDays() + a.bonus() + a.phucap());
    }
}
