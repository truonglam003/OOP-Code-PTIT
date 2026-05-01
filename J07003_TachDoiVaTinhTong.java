/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.io.File;
import java.io.FileNotFoundException;
import java.math.BigInteger;
import java.util.Scanner;

/**
 *
 * @author lamtr
 */
public class J07003_TachDoiVaTinhTong {
    public static void main(String[] args) throws FileNotFoundException {
        File f = new File("DATA.in");
        Scanner sc = new Scanner(f);
        String s = sc.nextLine();
        BigInteger tong = new BigInteger(s);
        while(tong.compareTo(BigInteger.TEN) > 0){
            s = tong.toString();
            int m = s.length() / 2;
            String tmpl = s.substring(0, m),
                   tmpr = s.substring(m);
            BigInteger l = new BigInteger(tmpl);
            BigInteger r = new BigInteger(tmpr);
            tong = l.add(r);
            System.out.println(tong);
        }
    }
}
