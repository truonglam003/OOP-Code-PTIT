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

class Match{
    private String teamid, teamname;
    private long doanhthu;

    public Match(String teamid, String teamname, long doanhthu) {
        this.teamid = teamid;
        this.teamname = teamname;
        this.doanhthu = doanhthu;
    }

    public String getTeamid() {
        return teamid;
    }

    public String getTeamname() {
        return teamname;
    }

    public long getDoanhthu() {
        return doanhthu;
    }
}

public class J05070_CauLacBoBongDa_2 {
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
        Match[] b = new Match[q];
        for(int i=0;i<q;i++){
            String in = sc.nextLine();
            String[] tmp = in.split("\\s+");
            String tendoi = "";
            long doanhthu = 0;
            for(int j=0;j<n;j++){
                if(tmp[0].substring(1, 3).equals(a[j].getId())){
                    tendoi = a[j].getName();
                    doanhthu = Long.parseLong(tmp[1]) * a[j].getTicket();
                }
            }
            b[i] = new Match(tmp[0], tendoi, doanhthu);
        }
        Arrays.sort(b, Comparator.comparing((Match p) -> p.getDoanhthu()).reversed()
                            .thenComparing((Match p) -> p.getTeamname()));
        for(int i=0;i<q;i++){
            System.out.printf("%s %s %d\n", b[i].getTeamid(), b[i].getTeamname(), b[i].getDoanhthu());
        }
    }
}
