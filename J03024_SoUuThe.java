/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.util.Scanner;
import java.util.regex.Pattern;

/**
 *
 * @author lamtr
 */
public class J03024_SoUuThe {
    
    public static boolean isValidNumber(String input) {
        String regex = "^-?\\d+(\\.\\d+)?$"; // Hỗ trợ số âm, số nguyên, và số thập phân
        return Pattern.matches(regex, input);
    }
    
    public static boolean checkzero(String s){
        if(s.charAt(0) == '0') return false;
        else return true;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while(t-- > 0){
            String s = sc.nextLine();
            if(!isValidNumber(s) || !checkzero(s)) System.out.println("INVALID");
            else{
                int chan = 0, le = 0;
                for(int i=0;i<s.length();i++){
                    Character tmp = s.charAt(i);
                    int tmpn = tmp - '0';
                    if(tmpn % 2 == 0) chan++;
                    else le++;
                }
                if((s.length() % 2 == 0 && chan > le) ||
                   (s.length() % 2 != 0 && chan < le)) System.out.println("YES");
                else System.out.println("NO");
            }
        }
    }
}