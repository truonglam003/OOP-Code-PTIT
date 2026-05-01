/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.util.Scanner;

/**
 *
 * @author lamtr
 */
class Point{
    private double x, y;

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }
    
    public double distance1(Point secondPoint){
        double dx = this.x - secondPoint.x;
        double dy = this.y - secondPoint.y;
        return Math.sqrt(dx * dx + dy * dy);
    }
    
    public static double distance2(Point p1, Point p2){
        double dx = p1.x - p2.x;
        double dy = p1.y - p2.y;
        return Math.sqrt(dx * dx + dy * dy);
    }
}

public class J04010_DienTichHinhTronNgoaiTiepTamGiac {
    public static boolean check(double a, double b, double c){
        if(a + b <= c || a + c <= b || b + c <= a) return false;
        return true;
    }
    
    public static double heron(double a, double b, double c){
        return Math.sqrt((a + b + c) * (a + b - c) * (b + c - a) * (c + a - b)) / 4.0;
    }
    
    public static double circlearea(double a, double b, double c){
        double bk = a * b * c / (4 * heron(a, b, c));
        return Math.PI * bk * bk;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            double a = sc.nextInt(),
                   b = sc.nextInt(),
                   c = sc.nextInt(),
                   d = sc.nextInt(),
                   e = sc.nextInt(),
                   f = sc.nextInt();
            Point t1 = new Point(a, b),
                  t2 = new Point(c, d),
                  t3 = new Point(e, f);
            double c1 = Point.distance2(t1, t2),
                   c2 = Point.distance2(t2, t3),
                   c3 = Point.distance2(t1, t3);
            if(!check(c1, c2, c3)) System.out.println("INVALID"); 
            else{
                double ans = circlearea(c1, c2, c3);
                System.out.printf("%.3f\n", ans);
            }
        }
    }
}
