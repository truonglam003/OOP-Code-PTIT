/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.util.Arrays;
import java.util.Scanner;

/**
 *
 * @author lamtr
 */
public class J02014_DiemCanBang {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            int n = sc.nextInt();
            int[] a = new int[n];
            for(int i=0;i<n;i++) a[i] = sc.nextInt();
            int suml = 0, sumr = Arrays.stream(a).sum();
            boolean ok = true;
            for(int i=0;i<n;i++){
                sumr -= a[i];
                if(suml == sumr){
                    System.out.println(i + 1);
                    ok = false;
                    break;
                }
                suml += a[i];
            }
            if(ok == true) System.out.println(-1);
        }
    }
}
