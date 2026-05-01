/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 *
 * @author lamtr
 */
public class J07021_ChuanHoaXauHoTenTrongFile {
    public static void main(String[] args) throws FileNotFoundException {
        File f = new File("DATA.in");
        Scanner sc = new Scanner(f);
        while(sc.hasNextLine()){
            String data = sc.nextLine();
            if(data.equals("END")) break;
            else{
                String[] a = data.split("\\s+");
                String tmp = "";
                for(int i=0;i<a.length;i++){
                    if(a[i].isEmpty()) continue;
                    tmp += a[i].substring(0, 1).toUpperCase() + a[i].substring(1).toLowerCase() + " ";
                }
                tmp.trim();
                System.out.println(tmp);
            }
        }
    }
}
