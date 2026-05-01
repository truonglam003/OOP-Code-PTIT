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

public class J05024_LietKeSinhVienTheoNganh {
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
        int q = sc.nextInt();
        sc.nextLine();
        while(q-- > 0){
            String checkclass = sc.nextLine();
            String check = "";
            if(checkclass.equals("Ke toan")) check = "DCKT";
            else if(checkclass.equals("Cong nghe thong tin")) check = "DCCN";
            else if(checkclass.equals("An toan thong tin")) check = "DCAT";
            else if(checkclass.equals("Vien thong")) check = "DCVT";
            else if(checkclass.equals("Dien tu")) check = "DCDT";
            System.out.printf("DANH SACH SINH VIEN NGANH %s:\n", checkclass.toUpperCase());
            for(int i=0;i<n;i++){
                if(a[i].getId().substring(3, 7).equals(check)) {
                    if((check.equals("DCCN") || check.equals("DCAT")) && a[i].getClassname().startsWith("E")) {
                        continue;
                    }
                    System.out.printf("%s %s %s %s\n", a[i].getId(), a[i].getName(), a[i].getClassname(),
                                                        a[i].getEmail());
                }
            }
        }
    }
}
