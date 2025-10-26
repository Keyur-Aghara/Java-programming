import java.util.Scanner;
class Circle{
	double r=0;
	double area=0;

	public void area(double r){
		this.r=r;
		this.area=Math.PI*r*r;
		System.out.println("area of circle is "+area);

	}
}
public class p1{
	public static void main(String[] args){
		Circle c=new Circle();
		Scanner sc=new Scanner(System.in);
		System.out.print("enter radius of circle: ");
		double r=sc.nextDouble();
		c.area(r);
		sc.close();
	}
}