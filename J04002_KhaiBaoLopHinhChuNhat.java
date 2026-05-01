/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.util.Scanner;

/**
 *
 * @author lamtr
 */
class HCN{
    private double height;
    private double width;
    private String color;
    
    public HCN(){
        this.height = 1;
        this.width = 1;
        this.color = "White";
    }
    
    public HCN(double height, double width, String color){
        this.height = height;
        this.width = width;
        this.color = color;
    }
    
    public double getWidth(){
        return width;
    }
    
    public void setWidth(double width){
        this.width = width;
    }
    
    public double getHeight(){
        return height;
    }
    
    public void setHeight(double height){
        this.height = height;
    }
    
    public String getColor(){
        return color;
    }
    
    public void setColor(String color){
        this.color = color;
    }
    
    public double findArea(){
        return width * height;
    }
    
    public double findPerimeter(){
        return (width + height) * 2;
    }
}

public class J04002_KhaiBaoLopHinhChuNhat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double w = sc.nextDouble(),
               h = sc.nextDouble();
        String c = sc.next();
        if(w <= 0 || h <= 0) System.out.println("INVALID");
        else{
            String formatc = c.substring(0,1).toUpperCase() + c.substring(1).toLowerCase();
            HCN rec = new HCN(h, w, formatc);
            System.out.printf("%.0f %.0f %s\n", rec.findPerimeter(), rec.findArea(), rec.getColor());
        }
    }
}
