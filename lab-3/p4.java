import java.util.Scanner;
public class p3{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("enter first number: ");
		int a=sc.nextInt();
		System.out.print("enter second number: ");
		int b=sc.nextInt();
		System.out.print("enter third number: ");
		int c=sc.nextInt();
		int d=(a>b && a>c)?a:((b>a && b>c)?b:c);
		System.out.println("maximum number is "+d);
	}
}