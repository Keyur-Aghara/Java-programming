import java.util.Scanner;
public class p3{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("what you want to do. enter celsius or fahrenheit");
		String str=sc.next();
		if(str.equals("celsius")){
			System.out.print("enter tem. in celsius: ");
			float a=sc.nextFloat();
			System.out.println((9*a/5)+32);
		}
		else if(str.equals("fahrenheit")){
			System.out.print("enter tem. in fahrenheit: ");
			float b=sc.nextFloat();
			System.out.println((b-32)*5/9);
		}
	}
}
