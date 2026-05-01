/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.util.Scanner;

/**
 *
 * @author lamtr
 */
public class J01003_GiaiPhuongTrinhBacNhat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt(), b = sc.nextInt();
        if(a == 0 && b == 0) System.out.println("VSN");
        else if(a == 0 && b != 0) System.out.println("VN");
        else System.out.printf("%.2f\n", -1 * (double)b / (double)a);
    }
}
