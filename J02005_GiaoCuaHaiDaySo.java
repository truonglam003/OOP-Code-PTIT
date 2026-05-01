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
public class J02005_GiaoCuaHaiDaySo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), m = sc.nextInt();
        Set<Integer> set1 = new TreeSet<>();
        Set<Integer> set2 = new TreeSet<>();
        for(int i=0;i<n;i++){
            int x = sc.nextInt();
            set1.add(x);
        }
        for(int i=0;i<m;i++){
            int x = sc.nextInt();
            set2.add(x);
        }
        set1.retainAll(set2);
        for(int x : set1) System.out.print(x + " ");
    }
}
