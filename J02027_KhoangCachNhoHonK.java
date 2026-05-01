/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.util.Arrays;
import java.util.Scanner;

/**
 *
 * @author lamtr
 */
public class J02027_KhoangCachNhoHonK {
    public static long count(int[] a, int l, int r, int k) {
        if (r - l <= 0) return 0L;
        long cnt = 0L;
        int j = l + 1;
        for (int i = l; i < r; i++) {
            if (j <= i) j = i + 1;
            while (j <= r && a[j] - a[i] < k) j++;
            cnt += (long)(j - i - 1);
        }
        return cnt;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = sc.nextInt();
            Arrays.sort(a);
            System.out.println(count(a, 0, n - 1, k));
        }
        sc.close();
    }
}
