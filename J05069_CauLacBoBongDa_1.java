/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.util.Scanner;

/**
 *
 * @author lamtr
 */
class Club{
    private String id, name;
    private long ticket;

    public Club(String id, String name, long ticket) {
        this.id = id;
        this.name = name;
        this.ticket = ticket;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public long getTicket() {
        return ticket;
    }
}

public class J05069_CauLacBoBongDa_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Club[] a = new Club[n];
        for(int i=0;i<n;i++){
            sc.nextLine();
            String id = sc.nextLine(),
                   name = sc.nextLine();
            long ticket = sc.nextLong();
            a[i] = new Club(id, name, ticket);
        }
        int q = sc.nextInt();
        sc.nextLine();
        for(int i=0;i<q;i++){
            String in = sc.nextLine();
            String[] tmp = in.split("\\s+");
            for(int j=0;j<n;j++){
                if(tmp[0].substring(1, 3).equals(a[j].getId())){
                    System.out.printf("%s %s %d\n", tmp[0], a[j].getName(), Long.parseLong(tmp[1]) * a[j].getTicket());
                }
            }
        }
    }
}
