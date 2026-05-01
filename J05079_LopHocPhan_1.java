
import java.io.FileNotFoundException;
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
class Mon{
    private String id, name, group, teacher;

    public Mon(String id, String name, String group, String teacher) {
        this.id = id;
        this.name = name;
        this.group = group;
        this.teacher = teacher;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getGroup() {
        return group;
    }

    public String getTeacher() {
        return teacher;
    }
}

public class J05079_LopHocPhan_1 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        Mon[] a = new Mon[n];
        for(int i=0;i<n;i++){
            String id = sc.nextLine(),
                   name = sc.nextLine(),
                   group = sc.nextLine(),
                   teacher = sc.nextLine();
            a[i] = new Mon(id, name, group, teacher);
        }
        Arrays.sort(a, Comparator.comparing((Mon p) -> p.getGroup()));
        int q = Integer.parseInt(sc.nextLine());
        while(q-- > 0){
            String id = sc.nextLine();
            for(int i=0;i<n;i++){
                if(id.equals(a[i].getId())){
                    System.out.println("Danh sach nhom lop mon " + a[i].getName() + ":");
                    break;
                }
            }
            for(int i=0;i<n;i++){
                if(id.equals(a[i].getId())){
                    System.out.printf("%s %s\n", a[i].getGroup(), a[i].getTeacher());
                }
            }
        }
    }
}
