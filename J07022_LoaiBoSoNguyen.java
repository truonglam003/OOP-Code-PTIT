/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.io.File;
import java.io.FileNotFoundException;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author lamtr
 */
public class J07022_LoaiBoSoNguyen {
    public static void main(String[] args) throws FileNotFoundException {
        File f = new File("DATA.in");
        Scanner sc = new Scanner(f);
        BigInteger MIN = BigInteger.valueOf(Integer.MIN_VALUE);
        BigInteger MAX = BigInteger.valueOf(Integer.MAX_VALUE);
        List<String> list = new ArrayList<>();
        while(sc.hasNext()){
            String token = sc.next();
            if(!token.matches("-?\\d+")){   // không phải số
                list.add(token);
            }
            else{
                BigInteger val = new BigInteger(token);
                if(val.compareTo(MIN) < 0 || val.compareTo(MAX) > 0){
                    list.add(token);   // số nhưng vượt ngoài int
                }
            }
        }
        Collections.sort(list);
        for(int i = 0; i < list.size(); i++){
            System.out.print(list.get(i) + " ");
        }
    }
}
