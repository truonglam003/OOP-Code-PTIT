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
public class J02026_DayConCoKPhanTu {
    public static int n, k, ok = 1;
    public static int[] a = new int[100];
    
    public static void sinh(){
        int i = k;
        while(i > 0 && a[i] == n - k + i) i--;
        if(i == 0) ok = 0;
        else{
            a[i]++;
            for(int j=i+1;j<=k;j++) a[j] = a[j - 1] + 1;
        }
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            n = sc.nextInt();
            k = sc.nextInt();
            ok = 1;
            int[] arr = new int[n];
            for(int i=0;i<n;i++) arr[i] = sc.nextInt();
            for(int i=1;i<=k;i++) a[i] = i;
            Arrays.sort(arr);
            while(ok == 1){
                for(int i=1;i<=k;i++){
                    System.out.print(arr[a[i] - 1] + " ");
                }
                System.out.println();
                sinh();
            }
        }
    }
}
