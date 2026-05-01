/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

/**
 *
 * @author lamtr
 */
class WordSet{
    private String s;

    public WordSet(String s) {
        this.s = s;
    }

    public String getS1() {
        return s;
    }

    public String getS2() {
        return s;
    }
    
    public String intersection(WordSet other){
        String[] a = this.s.trim().split("\\s+");
        String[] b = other.s.trim().split("\\s+");
        Set<String> st1 = new TreeSet<>();
        Set<String> st2 = new TreeSet<>();
        String ans = "";
        for(int i=0;i<a.length;i++) st1.add(a[i].toLowerCase());
        for(int i=0;i<b.length;i++) st2.add(b[i].toLowerCase());
        st1.retainAll(st2);
        for(String x : st1) ans += x + " ";
        return ans.trim();
    }
    
    public String union(WordSet other){
        String[] a = this.s.trim().split("\\s+");
        String[] b = other.s.trim().split("\\s+");
        Set<String> st = new TreeSet<>();
        String ans = "";
        for(int i=0;i<a.length;i++) st.add(a[i].toLowerCase());
        for(int i=0;i<b.length;i++) st.add(b[i].toLowerCase());
        for(String x : st) ans += x + " ";
        return ans.trim();
    }
}

public class J04022_Wordset {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        WordSet s1 = new WordSet(in.nextLine());
        WordSet s2 = new WordSet(in.nextLine());
        System.out.println(s1.union(s2));
        System.out.println(s1.intersection(s2));
    }
}
