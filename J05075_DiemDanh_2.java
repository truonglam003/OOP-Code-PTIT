/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.util.Scanner;

/**
 *
 * @author lamtr
 */
class SV{
    private String id, name, classname;

    public SV(String id, String name, String classname) {
        this.id = id;
        this.name = name;
        this.classname = classname;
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
}

class Diemdanh{
    private String stuid, classcheck;

    public Diemdanh(String stuid, String classcheck) {
        this.stuid = stuid;
        this.classcheck = classcheck;
    }

    public String getStuid() {
        return stuid;
    }

    public String getClasscheck() {
        return classcheck;
    }
    
    public int checkdd(){
        int cc = 10;
        for(int i=0;i<classcheck.length();i++){
            if(classcheck.charAt(i) == 'v') cc -= 2;
            else if(classcheck.charAt(i) == 'm') cc -= 1;
        }
        if(cc > 0) return cc;
        else return 0;
    }
}

public class J05075_DiemDanh_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        SV[] a = new SV[n];
        for(int i=0;i<n;i++){
            String id = sc.nextLine(),
                   name = sc.nextLine(),
                   classname = sc.nextLine();
            a[i] = new SV(id, name, classname);
        }
        Diemdanh[] b = new Diemdanh[n];
        for(int i=0;i<n;i++){
            String in = sc.nextLine();
            String[] tmp = in.split("\\s+");
            b[i] = new Diemdanh(tmp[0], tmp[1]);
        }
        String classn = sc.nextLine();
        for(int i=0;i<n;i++){
            if(a[i].getClassname().equals(classn)){
                System.out.printf("%s %s %s ", a[i].getId(), a[i].getName(), a[i].getClassname());
                for(int j=0;j<n;j++){
                    if(b[j].getStuid().equals(a[i].getId())){
                        System.out.print(b[j].checkdd());
                        if(b[j].checkdd() == 0) System.out.println(" KDDK");
                        else System.out.println();
                    }
                }
            }
        }
    }
}
