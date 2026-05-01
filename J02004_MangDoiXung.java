/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.util.Scanner;

/**
 *
 * @author lamtr
 */
public class J02004_MangDoiXung {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for(int tc = 0;tc < t;tc++){
            int n = sc.nextInt();
            int[] a = new int[n];
            for(int i=0;i<n;i++) a[i] = sc.nextInt();
            int l = 0, r = a.length - 1;
            boolean ok = true;
            while(l <= r){
                if(a[l] != a[r]){
                    ok = false;
                    break;
                }
                l++; r--;
            }
            if(ok) System.out.println("YES");
            else System.out.println("NO");
        }
    }
}
