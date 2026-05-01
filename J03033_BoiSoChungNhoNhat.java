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
public class J03033_BoiSoChungNhoNhat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while(t-- > 0){
            String a = sc.nextLine(), b = sc.nextLine();
            BigInteger n1 = new BigInteger(a),
                       n2 = new BigInteger(b);
            System.out.println(n1.multiply(n2).divide(n1.gcd(n2)));
        }
    }
}
