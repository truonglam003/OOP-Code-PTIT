/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

/**
 *
 * @author lamtr
 */
public class J03020_TimTuThuanNghichDaiNhat {
    public static boolean tn(String s){
        int l = 0, r = s.length() - 1;
        while(l <= r){
            if(s.charAt(l) != s.charAt(r)) return false;
            l++; r--;
        }
        return true;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedHashMap<String, Integer> mp = new LinkedHashMap<>();
        while(sc.hasNext()){
            String s = sc.next();
            if(mp.containsKey(s)){
                int times = mp.get(s);
                times++;
                mp.put(s, times);
            }
            else mp.put(s, 1);
        }
        int maxlen = 0;
        for(Map.Entry<String, Integer> entry : mp.entrySet()){
            if(entry.getKey().length() > maxlen && tn(entry.getKey())) maxlen = entry.getKey().length();
        }
        for(Map.Entry<String, Integer> entry : mp.entrySet()){
            if(entry.getKey().length() == maxlen && tn(entry.getKey())){
                System.out.println(entry.getKey() + " " + entry.getValue());
            }
        }
    }
}
