


import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author lamtr
 */
public class J02037_DayUuThe {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        while(t-- > 0){
            String s = sc.nextLine();
            String[] tmp = s.split("\\s+");
            int[] a = new int[tmp.length];
            for(int i=0;i<tmp.length;i++){
                a[i] = Integer.parseInt(tmp[i]);
            }
            int chan = 0, le = 0;
            for(int i=0;i<tmp.length;i++){
                if(a[i] % 2 == 0) chan++;
                else le++;
            }
            if((tmp.length % 2 == 0 && chan > le) || (tmp.length % 2 != 0 && chan < le)){
                System.out.println("YES");
            }
            else System.out.println("NO");
        }
    }
}
