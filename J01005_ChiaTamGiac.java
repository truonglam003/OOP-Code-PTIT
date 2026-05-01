/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.util.Scanner;

/**
 *
 * @author lamtr
 */
public class J01005_ChiaTamGiac {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            int n = sc.nextInt(), h = sc.nextInt();
            for(double i=1;i<n;i++){
                double kc = (double)h * Math.sqrt(i / (double)n);
                System.out.printf("%.6f ", kc);
            }
            System.out.println();
        }
    }
}
