/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.util.Scanner;

/**
 *
 * @author lamtr
 */
public class J01016_ChuSo4VaChuSo7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        int cs4 = 0, cs7 = 0;
        while(n > 0){
            if(n % 10 == 4) cs4++;
            else if(n % 10 == 7) cs7++;
            n /= 10;
        }
        if(cs4 + cs7 == 4 || cs4 + cs7 == 7) System.out.println("YES");
        else System.out.println("NO");
    }
}
