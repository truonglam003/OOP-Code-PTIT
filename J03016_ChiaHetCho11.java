/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.math.BigInteger;
import java.util.Scanner;

/**
 *
 * @author lamtr
 */
public class J03016_ChiaHetCho11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while(t-- > 0){
            String s = sc.nextLine();
            BigInteger n = new BigInteger(s),
                       eleven = new BigInteger("11");
            if(n.mod(eleven).compareTo(BigInteger.ZERO) == 0) System.out.println("1");
            else System.out.println("0");
        }
    }
}
