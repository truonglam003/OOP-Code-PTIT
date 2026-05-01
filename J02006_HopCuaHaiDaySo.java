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
public class J02006_HopCuaHaiDaySo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Set<Integer> s = new TreeSet<>();
        int n = sc.nextInt(), m = sc.nextInt();
        for(int i=0;i<n;i++){
            int x = sc.nextInt();
            s.add(x);
        }
        for(int i=0;i<m;i++){
            int x = sc.nextInt();
            s.add(x);
        }
        for(int x : s) System.out.print(x + " ");
    }
}
