/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.util.Scanner;

/**
 *
 * @author lamtr
 */
public class J01010_CatDoi {
    public static void cut(String s){
        String ans = "";
        boolean check = true;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i) == '0' || s.charAt(i) == '8' || s.charAt(i) == '9') ans += "0";
            else if(s.charAt(i) == '1') ans += "1";
            else{
                check = false;
                break;
            }
        }
        if(check == false) System.out.println("INVALID");
        else if(Long.parseLong(ans) == 0) System.out.println("INVALID");
        else System.out.println(Long.parseLong(ans));  
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for(int tc=0;tc<t;tc++){
            String s = sc.next();
            cut(s);
        }
    }
}
