/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

/**
 *
 * @author lamtr
 */
class SV{
    private String name;
    private int ans, sub;

    public SV(String name, int ans, int sub) {
        this.name = name;
        this.ans = ans;
        this.sub = sub;
    }

    public String getName() {
        return name;
    }

    public int getAns() {
        return ans;
    }

    public int getSub() {
        return sub;
    }
}

public class J05042_BangXepHang {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        SV[] a = new SV[n];
        for(int i=0;i<n;i++){
            sc.nextLine();
            String name = sc.nextLine();
            int ans = sc.nextInt(),
                sub = sc.nextInt();
            a[i] = new SV(name, ans, sub);
        }
        Arrays.sort(a, Comparator.comparing((SV p) -> p.getAns()).reversed()
                            .thenComparing((SV p) -> p.getSub())
                            .thenComparing((SV p) -> p.getName()));
        for(int i=0;i<n;i++){
            System.out.printf("%s %d %d\n", a[i].getName(), a[i].getAns(), a[i].getSub());
        }
    }
}
