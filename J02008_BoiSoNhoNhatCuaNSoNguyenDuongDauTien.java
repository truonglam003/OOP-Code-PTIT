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
public class J02008_BoiSoNhoNhatCuaNSoNguyenDuongDauTien {
    public static BigInteger lcm(BigInteger a, BigInteger b){
        return a.multiply(b).divide(a.gcd(b));
    }
    
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            int n = sc.nextInt();
            BigInteger ans = BigInteger.ONE;
            for(int i=1;i<=n;i++){
                ans = lcm(ans, BigInteger.valueOf(i));
            }
            System.out.println(ans);
        }
    }
}
