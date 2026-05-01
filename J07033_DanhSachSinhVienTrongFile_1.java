/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.io.File;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

/**
 *
 * @author lamtr
 */
class SinhVien{
    private String id, name, classname, email;

    public SinhVien(String id, String name, String classname, String email) {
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
    
    public String chuanHoa(){
        String[] parts = name.trim().toLowerCase().split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (String part : parts) {
            sb.append(part.substring(0, 1).toUpperCase())
              .append(part.substring(1))
              .append(" ");
        }
        return sb.toString().trim();
    }
}

public class J07033_DanhSachSinhVienTrongFile_1 {
    public static void main(String[] args) throws FileNotFoundException {
        File f = new File("SINHVIEN.in");
        Scanner sc = new Scanner(f);
        int n = Integer.parseInt(sc.nextLine());
        SinhVien[] a = new SinhVien[n];
        for(int i=0;i<n;i++){
            String id = sc.nextLine(),
                   name = sc.nextLine(),
                   classname = sc.nextLine(),
                   email = sc.nextLine();
            a[i] = new SinhVien(id, name, classname, email);
        }
        Arrays.sort(a, Comparator.comparing((SinhVien p) -> p.getId()));
        for(int i=0;i<n;i++){
            System.out.printf("%s %s %s %s\n", a[i].getId(), a[i].chuanHoa(), a[i].getClassname(), a[i].getEmail());
        }
    }
}
