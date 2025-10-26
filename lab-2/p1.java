import java.util.Scanner;
public class p1{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("enter number: ");
		int a=sc.nextInt();
		System.out.print("enter number: ");
		int b=sc.nextInt();
		System.out.print("enter string: ");
		String str=sc.next();
		if(str.equals("add")){
			System.out.print("Result is ");
			System.out.println(a+b);
		}
		else if(str.equals("sub")){
			System.out.print("Result is ");
			System.out.println(a-b);
		}
		else if(str.equals("mul")){
			System.out.print("Result is ");
			System.out.println(a*b);
		}
		else if(str.equals("div")){
			System.out.print("Result is ");
			System.out.println(a/b);
		}
	}
}