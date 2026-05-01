
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author lamtr
 */
public class J07011_ThongKeTuKhacNhauTrongFileVanBan {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("VANBAN.in"));
        int n = Integer.parseInt(sc.nextLine());
        HashMap<String, Integer> mp = new HashMap<>();
        for(int i=0;i<n;i++){
            String[] tmp = sc.nextLine().toLowerCase().split("[ ,.?!:;()/ -]+");
            for(int j=0;j<tmp.length;j++){
                if(mp.containsKey(tmp[j])){
                    int times = mp.get(tmp[j]);
                    times++;
                    mp.put(tmp[j], times);
                }
                else mp.put(tmp[j], 1);
            }
        }
        ArrayList<Map.Entry<String, Integer>> list = new ArrayList<>(mp.entrySet());
        list.sort(Comparator.comparing((Map.Entry<String, Integer> p) -> p.getValue()).reversed()
                        .thenComparing((Map.Entry<String, Integer> p) -> p.getKey()));
        for(Map.Entry<String, Integer> x : list){
            System.out.println(x.getKey() + " " + Integer.toString(x.getValue()));
        }
    }
}
