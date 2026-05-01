/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.util.Scanner;

/**
 *
 * @author lamtr
 */
public class J01025_HinhVuong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x1 = sc.nextInt(), y1 = sc.nextInt(), z1 = sc.nextInt(), t1 = sc.nextInt();
        int x2 = sc.nextInt(), y2 = sc.nextInt(), z2 = sc.nextInt(), t2 = sc.nextInt();
        int x_min = Math.min(x1, x2), y_min = Math.min(y1, y2), x_max = Math.max(z1, z2), y_max = Math.max(t1, t2);
        int x = x_max - x_min, y = y_max - y_min;
        System.out.println((int)Math.pow(Math.max(x, y), 2));
    }
}
