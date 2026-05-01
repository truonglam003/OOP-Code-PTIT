/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */



import java.io.File;
import java.io.FileNotFoundException;
import java.math.BigInteger;
import java.util.Scanner;

public class J07002_TinhTong {
    public static void main(String[] args) throws FileNotFoundException {
        File f = new File("DATA.in");
        Scanner sc = new Scanner(f);
        BigInteger MIN = BigInteger.valueOf(Integer.MIN_VALUE);
        BigInteger MAX = BigInteger.valueOf(Integer.MAX_VALUE);
        long tong = 0;
        while(sc.hasNext()){
            String token = sc.next();
            if(token.matches("-?\\d+")){
                BigInteger val = new BigInteger(token);
                if(val.compareTo(MIN) >= 0 && val.compareTo(MAX) <= 0){
                    tong += val.intValue();
                }
            }
        }
        System.out.println(tong);
    }
}
