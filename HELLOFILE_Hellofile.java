/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 *
 * @author lamtr
 */
public class HELLOFILE_Hellofile {
    public static void main(String[] args) throws FileNotFoundException{
        File fl = new File("Hello.txt");
        Scanner sc = new Scanner(fl);
        while(sc.hasNextLine()){
            String data = sc.nextLine();
            System.out.println(data);
        }
    }
}
