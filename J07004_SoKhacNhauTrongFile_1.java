/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.TreeMap;

/**
 *
 * @author lamtr
 */
public class J07004_SoKhacNhauTrongFile_1 {
    public static void main(String[] args) throws FileNotFoundException {
        File f = new File("DATA.in");
        Scanner sc = new Scanner(f);
        TreeMap<Integer, Integer> mp = new TreeMap<>();
        while(sc.hasNextLine()){
            String data = sc.nextLine();
            String[] a = data.split("\\s+");
            for(int i=0;i<a.length;i++){
                int n = Integer.parseInt(a[i]);
                if(mp.containsKey(n)){
                    int times = mp.get(n);
                    times++;
                    mp.put(n, times);
                }
                else mp.put(n, 1);
            }
        }
        for(Integer key : mp.keySet()){
            System.out.printf("%d %d\n", key, mp.get(key));
        }
    }
}
