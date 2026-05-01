/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

/**
 *
 * @author lamtr
 */
class Person{
    private String name, birth;

    public Person(String name, String birth) {
        this.name = name;
        this.birth = birth;
    }

    public String getName() {
        return name;
    }

    public String getBirth() {
        return birth;
    }
    
    public LocalDate getDate(){
        DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return LocalDate.parse(birth, f);
    }
}

public class J05032_TreNhat_GiaNhat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        Person[] a = new Person[n];
        for(int i=0;i<n;i++){
            String name = sc.next(),
                   birth = sc.next();
            a[i] = new Person(name, birth);
        }
        Arrays.sort(a, Comparator.comparing((Person p) -> p.getDate()));
        System.out.println(a[n - 1].getName());
        System.out.println(a[0].getName());
    }
}
