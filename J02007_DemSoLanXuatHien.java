/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 *
 * @author lamtr
 */
public class J02007_DemSoLanXuatHien {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for(int tc=1;tc<=t;tc++){
            int n = sc.nextInt();
            int[] a = new int[n];
            Map<Integer, Integer> mp = new HashMap<>();
            for(int i=0;i<n;i++){
                a[i] = sc.nextInt();
                if(mp.containsKey(a[i])){
                    int times = mp.get(a[i]);
                    times++;
                    mp.put(a[i], times++);
                }
                else mp.put(a[i], 1);
            }
            System.out.printf("Test %d:\n", tc);
            for(int i=0;i<n;i++){
                if(mp.containsKey(a[i])){
                    System.out.printf("%d xuat hien %d lan\n", a[i], mp.get(a[i]));
                    mp.remove(a[i]);
                }
            }
        }
    }
}
