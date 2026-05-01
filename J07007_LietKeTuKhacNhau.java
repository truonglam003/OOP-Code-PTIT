/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.TreeSet;

/**
 *
 * @author lamtr
 */
public class J07007_LietKeTuKhacNhau {
    public static void main(String[] args) throws FileNotFoundException {
        File f = new File("VANBAN.in");
        Scanner sc = new Scanner(f);
        TreeSet<String> ts = new TreeSet<>();
        while(sc.hasNextLine()){
            String data = sc.nextLine();
            String[] a = data.split("\\s+");
            for(int i=0;i<a.length;i++) ts.add(a[i].toLowerCase());
        }
        for(String x:ts) System.out.println(x);
    }
}
