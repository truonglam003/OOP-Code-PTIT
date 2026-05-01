/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.util.Scanner;

/**
 *
 * @author lamtr
 */
public class J02020_LietKeToHop_1 {
    static int n, k, ok = 1;
    static int[] a = new int[100];
    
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
        n = sc.nextInt();
        k = sc.nextInt();
        for(int i=1;i<=k;i++) a[i] = i;
        ok = 1;
        int cnt = 0;
        while(ok == 1){
            for(int i=1;i<=k;i++){
                System.out.print(a[i] + " ");
            }
            System.out.println();
            sinh();
            cnt++;
        }
        System.out.printf("Tong cong co %d to hop", cnt);
    }
}
