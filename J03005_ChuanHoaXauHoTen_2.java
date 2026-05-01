/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.util.Scanner;

/**
 *
 * @author lamtr
 */
public class J03005_ChuanHoaXauHoTen_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while(t-- > 0){
            String s = sc.nextLine();
            s = s.trim();
            s = s.toLowerCase();
            String[] a = s.split("\\s+");
            for(int i=1;i<a.length;i++){
                System.out.print(Character.toUpperCase(a[i].charAt(0)) + a[i].substring(1));
                if(i < a.length - 1) System.out.print(" ");
            }
            System.out.print(", ");
            System.out.println(a[0].toUpperCase());
        }
    }
}
