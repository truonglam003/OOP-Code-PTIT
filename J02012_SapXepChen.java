/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.util.Scanner;

/**
 *
 * @author lamtr
 */
public class J02012_SapXepChen {
    public static void insertionSort(int a[], int n){
        System.out.print("Buoc 0: " + a[0]);
        System.out.println();
        for(int i=1;i<n;i++){
            int pos = i - 1, val = a[i];
            while(pos >= 0 && val < a[pos]){
                a[pos + 1] = a[pos];
                pos--;
            }
            a[pos + 1] = val;
            System.out.printf("Buoc %d: ", i);
            for(int j = 0; j <= i; j++) {
                System.out.print(a[j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for(int i=0;i<n;i++){
            a[i] = sc.nextInt();
        }
        insertionSort(a, n);
    }
}
