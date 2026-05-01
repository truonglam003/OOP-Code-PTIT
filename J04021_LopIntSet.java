
import java.util.Scanner;
import java.util.TreeSet;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author lamtr
 */
class IntSet{
    private TreeSet<Integer> s;
    
    public IntSet(int[] a){
        s = new TreeSet<>();
        for(int x : a) s.add(x);
    }
    
    public TreeSet<Integer> getS(){
        return s;
    }
    
    public IntSet union(IntSet other){
        TreeSet<Integer> tmp = new TreeSet<>(this.s);
        tmp.addAll(other.s);
        IntSet ans = new IntSet(new int[0]);
        ans.s = tmp;
        return ans;
    }

    @Override
    public String toString() {
        String ans = "";
        for(int x : s) ans += x + " ";
        return ans.trim();
    }
}

public class J04021_LopIntSet {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), m = sc.nextInt(), a[] = new int[n], b[] = new int[m];
        for(int i = 0; i<n; i++) a[i] = sc.nextInt();
        for(int i = 0; i<m; i++) b[i] = sc.nextInt();
        IntSet s1 = new IntSet(a);
        IntSet s2 = new IntSet(b);
        IntSet s3 = s1.union(s2);
        System.out.println(s3);
    }
}
