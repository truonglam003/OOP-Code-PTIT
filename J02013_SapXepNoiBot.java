/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.util.Scanner;

/**
 *
 * @author lamtr
 */
public class J02013_SapXepNoiBot {
    public static void swap(int a[], int i, int j){
        int tmp = a[i];
        a[i] = a[j];
        a[j] = tmp;
    }
    
    public static void bubbleSort(int a[], int n){
        for(int i=0;i<n-1;i++){
            boolean swapped = false;
            for(int j=0;j<n-i-1;j++){
                if(a[j] > a[j + 1]){
                    swap(a, j, j + 1);
                    swapped = true;
                }
            }
            if(swapped == true){
                System.out.printf("Buoc %d: ", i + 1);
                for(int k=0;k<n;k++) System.out.printf(a[k] + " ");
                System.out.println();
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for(int i=0;i<n;i++){
            a[i] = sc.nextInt();
        }
        bubbleSort(a, n);
    }
}
