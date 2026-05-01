/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.util.Scanner;

/**
 *
 * @author lamtr
 */
public class J01008_PhanTichThuaSoNguyenTo {
    public static void solve(int n){
        for(int i=2;i*i<=n;i++){
            int cnt = 0;
            while(n % i == 0){
                cnt++;
                n /= i;
            }
            if(cnt > 0) System.out.print(i + "(" + cnt + ")" + " ");
        }
        if(n == 1) System.out.println();
        else if(n > 1) System.out.println(n + "(" + 1 + ")");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for(int tc = 0;tc < t;tc++){
            int n = sc.nextInt();
            System.out.print("Test " + (tc + 1) + ": ");
            solve(n);
        }
    }
}
