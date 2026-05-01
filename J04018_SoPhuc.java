
import java.io.IOException;
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author lamtr
 */
class SoPhuc{
    private int real, imag;

    public SoPhuc(int real, int imag) {
        this.real = real;
        this.imag = imag;
    }

    public int getReal() {
        return real;
    }

    public int getImag() {
        return imag;
    }
    
    public String cong(SoPhuc other){
        int newreal = this.real + other.real;
        int newimag = this.imag + other.imag;
        return String.format("%d:%d", newreal, newimag);
    }
    
    public String nhan(SoPhuc other){
        int newreal = (this.real * other.real) - (this.imag * other.imag);
        int newimag = (this.imag * other.real) + (this.real * other.imag);
        return String.format("%d:%d", newreal, newimag);
    }
    
    public String toString(){
        if(imag < 0) return String.format("%d - %di", real, -imag);
        else return String.format("%d + %di", real, imag);
    }
}

public class J04018_SoPhuc {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());
        while(t-- > 0){
            String[] tmp = sc.nextLine().split("\\s+");
            SoPhuc a = new SoPhuc(Integer.parseInt(tmp[0]), Integer.parseInt(tmp[1]));
            SoPhuc b = new SoPhuc(Integer.parseInt(tmp[2]), Integer.parseInt(tmp[3]));
            String[] sum = a.cong(b).split(":");
            SoPhuc s = new SoPhuc(Integer.parseInt(sum[0]), Integer.parseInt(sum[1]));
            String[] noc = s.nhan(a).split(":");
            SoPhuc c = new SoPhuc(Integer.parseInt(noc[0]), Integer.parseInt(noc[1]));
            String[] nod = s.nhan(s).split(":");
            SoPhuc d = new SoPhuc(Integer.parseInt(nod[0]), Integer.parseInt(nod[1]));
            System.out.print(c);
            System.out.print(", ");
            System.out.println(d);
        }
    }
}
