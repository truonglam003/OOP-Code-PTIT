
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author lamtr
 */
class Pair<A, B>{
    private A st;
    private B nd;

    public Pair(A st, B nd) {
        this.st = st;
        this.nd = nd;
    }

    public A getSt() {
        return st;
    }

    public B getNd() {
        return nd;
    }
    
    public boolean primenum(int n){
        if(n < 2) return false;
        for(int i=2;i*i<=n;i++){
            if(n % i == 0) return false;
        }
        return true;
    }
    
    public boolean isPrime(){
        return primenum((Integer) st) && primenum((Integer) nd);
    }
    
    public String toString(){
        return st + " " + nd;
    }
}

public class J04020_LopPair {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            int n = sc.nextInt();
            boolean check = false;
            for(int i = 2; i <= 2*Math.sqrt(n); i++){
                Pair<Integer, Integer> p = new Pair<>(i, n-i);
                if(p.isPrime()){
                    System.out.println(p);
                    check = true;
                    break; 
                }
            }
            if(!check) System.out.println(-1);
        }
    }
}
