/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

/**
 *
 * @author lamtr
 */
public class J02025_DayConCoTongNguyenTo {
    public static boolean nt(int n){
        if(n < 2) return false;
        for(int i=2;i*i<=n;i++){
            if(n % i == 0) return false;
        }
        return true;
    }
    
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] < arr[j + 1]) {
                    int tmp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = tmp;
                }
            }
        }
    }
    
    public static int n, k, ok = 1;
    public static int[] a = new int[100];
    
    public static void sinh(){
        int i = k;
        while(i > 0 && a[i] == n - k + i) i--;
        if(i == 0) ok = 0;
        else{
            a[i]++;
            for(int j=i+1;j<=k;j++) a[j] = a[j - 1] + 1;
        }
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            n = sc.nextInt();
            int[] arr = new int[n];
            for(int i=0;i<n;i++) arr[i] = sc.nextInt();
            bubbleSort(arr);
            ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
            for(k=1;k<=n;k++){
                for(int i=1;i<=k;i++) a[i] = i;
                ok = 1;
                while(ok == 1){
                    int s = 0;
                    ArrayList<Integer> tmp = new ArrayList<>();
                    for(int i=1;i<=k;i++){
                        s += arr[a[i] - 1];
                        tmp.add(arr[a[i] - 1]);
                    }
                    if(nt(s)) ans.add(tmp);
                    sinh();
                }
            }
            ans.sort(new Comparator<ArrayList<Integer>>() {
                @Override
                public int compare(ArrayList<Integer> o1, ArrayList<Integer> o2) {
                    int len = Math.min(o1.size(), o2.size());
                    for (int i = 0; i < len; i++) {
                        int cmp = o1.get(i).compareTo(o2.get(i));
                        if(cmp != 0) return cmp;
                    }
                    return Integer.compare(o1.size(), o2.size()); 
                }
            });
            for(ArrayList<Integer> x : ans){
                for(Integer id : x){
                    System.out.print(id + " ");
                }
                System.out.println();
            }
        }
    }
}
