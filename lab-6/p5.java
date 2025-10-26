import java.util.*;
class Complex{
    int i=0;
    int r=0;
    public Complex(int i,int r){
        this.i=i;
        this.r=r;
    }
    public int getr(){
        return r;
    }
    public int geti(){
        return i;
    }
    public Complex add(Complex other){
        int newr=this.r+other.r;
        int newi=this.i+other.i;
        return new Complex(newi,newr);
    }
    public String toString() {
        if (i >= 0) {
            return r+" + "+i+ "i";
        } else {
            return r+" - "+Math.abs(i)+"i";
        }
    }
}
public class p5 {
    public static void main(String[] args) {
        Complex c1=new Complex(0,0);
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the real part of first complex number");
        c1.r=sc.nextInt();
        System.out.println("Enter the imaginary part of first complex number");
        c1.i=sc.nextInt();
        Complex c2=new Complex(0,0);
        System.out.println("Enter the real part of second complex number");
        c2.r=sc.nextInt();
        System.out.println("Enter the imaginary part of first complex number");
        c2.i=sc.nextInt();
        Complex sum = c1.add(c2);
        System.out.println("Sum: " + sum);
        sc.close();
    }
}