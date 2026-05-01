/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.util.Scanner;

/**
 *
 * @author lamtr
 */
public class J03008_SoDep3 {
    public static boolean checktn(String s){
        int l = 0, r = s.length() - 1;
        while(l <= r){
            if(s.charAt(l) != s.charAt(r)) return false;
            l++;
            r--;
        }
        return true;
    }
    
    public static boolean nt(int n){
        if(n < 2) return false;
        for(int i=2;i*i<=n;i++){
            if(n % i == 0) return false;
        }
        return true;
    }
    
    public static boolean checknt(String s){
        for(int i=0;i<s.length();i++){
            int tmp = s.charAt(i) - '0';
            if(!nt(tmp)) return false;
        }
        return true;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while(t-- > 0){
            String s = sc.nextLine();
            if(checktn(s) && checknt(s)) System.out.println("YES");
            else System.out.println("NO");
        }
    }
}

/*
3
123456787654321
235755557532
2222333355557777235775327777555533332222
*/