/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.util.Scanner;

/**
 *
 * @author lamtr
 */
public class J03040_BienSoDep {
    public static boolean tang(String s){
        for(int i=0;i<s.length()-1;i++){
            if(s.charAt(i + 1) <= s.charAt(i)) return false;
        }
        return true;
    }
    
    public static boolean bang(String s){
        for(int i=0;i<s.length()-1;i++){
            if(s.charAt(i + 1) != s.charAt(i)) return false;
        }
        return true;
    }
    
    public static boolean badauhaicuoi(String s){
        if(s.charAt(0) == s.charAt(1) && s.charAt(1) == s.charAt(2) && s.charAt(3) == s.charAt(4)) return true;
        else return false;
    }
    
    public static boolean check68(String s){
        for(int i=0;i<s.length();i++){
            if(s.charAt(i) != '6' && s.charAt(i) != '8') return false;
        }
        return true;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while(t-- > 0){
            String s = sc.nextLine();
            String tmp = Character.toString(s.charAt(5)) + Character.toString(s.charAt(6)) + 
                         Character.toString(s.charAt(7)) + Character.toString(s.charAt(9)) + 
                         Character.toString(s.charAt(10));
            if(tang(tmp) || bang(tmp) || badauhaicuoi(tmp) || check68(tmp)) System.out.println("YES");
            else System.out.println("NO");
        }
    }
}
