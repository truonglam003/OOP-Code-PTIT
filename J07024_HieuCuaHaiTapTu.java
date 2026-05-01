/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;
import java.util.TreeSet;

/**
 *
 * @author lamtr
 */
class WordSet{
    private TreeSet<String> s = new TreeSet<>();

    public WordSet(String file) throws FileNotFoundException {
        Scanner sc = new Scanner(new File(file));
        while(sc.hasNext()){
            s.add(sc.next().toLowerCase());
        }
    }
    
    public WordSet(TreeSet<String> set){
        this.s = set;
    }
    
    public WordSet difference(WordSet other){
        TreeSet<String> ans = new TreeSet<>();
        for(String x : this.s){
            if(!other.s.contains(x)) ans.add(x);
        }
        return new WordSet(ans);
    }

    @Override
    public String toString() {
        String ans = "";
        for (String x : s) {
            ans += x + " ";
        }
        return ans.trim();
    }
}

public class J07024_HieuCuaHaiTapTu {
    public static void main(String[] args) throws IOException {
        WordSet s1 = new WordSet("DATA1.in");
        WordSet s2 = new WordSet("DATA2.in");
        System.out.println(s1.difference(s2));
        System.out.println(s2.difference(s1));
    }
}
