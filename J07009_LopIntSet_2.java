/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import java.util.TreeSet;

/**
 *
 * @author lamtr
 */
class IntSet{
    private TreeSet<Integer> s;

    public IntSet(int[] a) {
        s = new TreeSet<>();
        for(int x : a) s.add(x);
    }

    public TreeSet<Integer> getS() {
        return s;
    }
    
    public IntSet intersection(IntSet other){
        TreeSet<Integer> ans = new TreeSet<>(s);
        ans.retainAll(other.s);
        IntSet newans = new IntSet(new int[0]);
        newans.s = ans;
        return newans;
    }

    @Override
    public String toString() {
        String ans = "";
        for(int x : s) ans += x + " ";
        return ans.trim();
    }
}

public class J07009_LopIntSet_2 {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(new File("DATA.in"));
        int n = sc.nextInt(), m = sc.nextInt(), a[] = new int[n], b[] = new int[m];
        for(int i = 0; i<n; i++) a[i] = sc.nextInt();
        for(int i = 0; i<m; i++) b[i] = sc.nextInt();
        IntSet s1 = new IntSet(a);
        IntSet s2 = new IntSet(b);
        IntSet s3 = s1.intersection(s2);
        System.out.println(s3);
    }
}
