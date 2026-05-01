/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.util.Scanner;

/**
 *
 * @author lamtr
 */
public class J03007_SoDep_2 {
    public static int tongcs(String s){
        int sum = 0;
        for(int i=0;i<s.length();i++){
            int tmp = s.charAt(i) - '0';
            sum += tmp;
        }
        return sum;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while(t-- > 0){
            String s = sc.nextLine();
            if(s.charAt(0) == '8' && s.charAt(s.length() - 1) == '8' && tongcs(s) % 10 == 0) System.out.println("YES");
            else System.out.println("NO");
        }
    }
}