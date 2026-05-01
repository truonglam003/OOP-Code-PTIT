/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.util.Scanner;

/**
 *
 * @author lamtr
 */
public class J01012_UocSoChiaHetCho2 {
    public static int uoc(int n){
        int cnt = 0;
        for(int i=1;i*i<=n ;i++){
            if(n % i == 0){
                if(i % 2 == 0) cnt++;
                if((n / i) != i && (n / i) % 2 == 0) cnt++;
            }
        }
        return cnt;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for(int tc = 0;tc < t;tc++){
            int n = sc.nextInt();
            System.out.println(uoc(n));
        }
    }
}
