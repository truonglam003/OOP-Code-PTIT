/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.util.Scanner;

/**
 *
 * @author lamtr
 */
public class J01026_SoChinhPhuong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for(int tc = 0;tc < t;tc++){
            int n = sc.nextInt();
            double scptmp = Math.sqrt((double)n);
            int scp = (int)scptmp;
            if(n == scp * scp) System.out.println("YES");
            else System.out.println("NO");
        }
    }
}
