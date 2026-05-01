/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 *
 * @author lamtr
 */
public class J03010_DiaChiEmail {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        Map<String, Integer> mp = new HashMap<>();
        while(t-- > 0){
            String s = sc.nextLine(), ans = "";
            s = s.trim();
            s = s.toLowerCase();
            String[] a = s.split("\\s+");
            ans += a[a.length - 1];
            for(int i=0;i<a.length - 1;i++){
                ans += Character.toString(a[i].charAt(0));
            }
            if(mp.containsKey(ans)){
                int times = mp.get(ans);
                times++;
                System.out.print(ans + times);
                mp.put(ans, times++);
            }
            else{
                System.out.print(ans);
                mp.put(ans, 1);
            }
            System.out.println("@ptit.edu.vn");
        }
    }
}