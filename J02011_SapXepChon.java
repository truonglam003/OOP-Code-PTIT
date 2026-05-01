/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.util.Scanner;

/**
 *
 * @author lamtr
 */
public class J02011_SapXepChon {
    public static void swap(int a[], int i, int j){
        int tmp = a[i];
        a[i] = a[j];
        a[j] = tmp;
    }
    
    public static void selectionSort(int a[], int n){
        for(int i=0;i<n-1;i++){
            int min_pos = i;
            for(int j=i+1;j<n;j++){
                if(a[j] < a[min_pos]) min_pos = j;
            }
            swap(a, i, min_pos);
            System.out.printf("Buoc %d: ", i + 1);
            for(int k=0;k<n;k++) System.out.print(a[k] + " ");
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
        selectionSort(a, n);
    }
}
