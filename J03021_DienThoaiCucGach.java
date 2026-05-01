/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.util.Scanner;

/**
 *
 * @author lamtr
 */
public class J03021_DienThoaiCucGach {
    
    public static boolean check(String s){
        int l = 0, r = s.length() - 1;
        while(l <= r){
            if(s.charAt(l) != s.charAt(r)) return false;
            l++; r--;
        }
        return true;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while(t-- > 0){
            String s = sc.nextLine(), ans = "";
            for(int i=0;i<s.length();i++){
                if(s.charAt(i) == 'A' || s.charAt(i) == 'B' || s.charAt(i) == 'C' ||
                   s.charAt(i) == 'a' || s.charAt(i) == 'b' || s.charAt(i) == 'c') ans += "2";
                else if(s.charAt(i) == 'D' || s.charAt(i) == 'E' || s.charAt(i) == 'F' ||
                        s.charAt(i) == 'd' || s.charAt(i) == 'e' || s.charAt(i) == 'f') ans += "3";
                else if(s.charAt(i) == 'G' || s.charAt(i) == 'H' || s.charAt(i) == 'I' ||
                        s.charAt(i) == 'g' || s.charAt(i) == 'h' || s.charAt(i) == 'i') ans += "4";
                else if(s.charAt(i) == 'J' || s.charAt(i) == 'K' || s.charAt(i) == 'L' ||
                        s.charAt(i) == 'j' || s.charAt(i) == 'k' || s.charAt(i) == 'l') ans += "5";
                else if(s.charAt(i) == 'M' || s.charAt(i) == 'N' || s.charAt(i) == 'O' ||
                        s.charAt(i) == 'm' || s.charAt(i) == 'n' || s.charAt(i) == 'o') ans += "6";
                else if(s.charAt(i) == 'P' || s.charAt(i) == 'Q' || s.charAt(i) == 'R' || s.charAt(i) == 'S' ||
                        s.charAt(i) == 'p' || s.charAt(i) == 'q' || s.charAt(i) == 'r' || s.charAt(i) == 's') ans += "7";
                else if(s.charAt(i) == 'T' || s.charAt(i) == 'U' || s.charAt(i) == 'V' ||
                        s.charAt(i) == 't' || s.charAt(i) == 'u' || s.charAt(i) == 'v') ans += "8";
                else ans += "9";
            }
            if(check(ans)) System.out.println("YES");
            else System.out.println("NO");
        }
    }
}

/*
2
BOHIMA
IamACoder
*/