/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

/**
 *
 * @author lamtr
 */
public class J07072_ChuanHoaVaSapXep {
    public static String formatName(String name){
        String[] a = name.trim().split("\\s+");
        String newname = "";
        for(int i=0;i<a.length;i++){
            newname += a[i].substring(0, 1).toUpperCase() + a[i].substring(1).toLowerCase() + " ";
        }
        return newname.trim();
    }
    
    public static void main(String[] args) throws FileNotFoundException {
        File f = new File("DANHSACH.in");
        Scanner sc = new Scanner(f);
        ArrayList<String> a = new ArrayList<>();
        while(sc.hasNextLine()){
            a.add(formatName(sc.nextLine()));
        }
        a.sort(new Comparator<String>(){
            @Override
            public int compare(String o1, String o2){
                String[] tmpo1 = o1.trim().split("\\s+");
                String[] tmpo2 = o2.trim().split("\\s+");
                String newo1 = tmpo1[tmpo1.length - 1],
                       newo2 = tmpo2[tmpo2.length - 1];
                for(int i=0;i<tmpo1.length-1;i++) newo1 += " " + tmpo1[i];
                for(int i=0;i<tmpo2.length-1;i++) newo2 += " " + tmpo2[i];
                return newo1.compareTo(newo2);
            }
        });
        for(String x : a) System.out.println(x);
    }
}
