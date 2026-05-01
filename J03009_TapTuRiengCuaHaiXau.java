/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

/**
 *
 * @author lamtr
 */
public class J03009_TapTuRiengCuaHaiXau {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while(t-- > 0){
            String s1 = sc.nextLine(), 
                   s2 = sc.nextLine();
            String[] sn1 = s1.split("\\s+"),
                     sn2 = s2.split("\\s+");
            Set<String> se1 = new TreeSet<>(),
                        se2 = new TreeSet<>();
            for(int i=0;i<sn1.length;i++) se1.add(sn1[i]);
            for(int i=0;i<sn2.length;i++) se2.add(sn2[i]);
            Set<String> ans = new TreeSet<>(se1);
            ans.removeAll(se2);
            for(String x: ans) System.out.print(x + " ");
            System.out.println();
        }
    }
}