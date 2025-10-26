import java.util.Scanner;
public class p4{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("enter number: ");
		int a=sc.nextInt();
		System.out.print("enter number: ");
		int b=sc.nextInt();
		System.out.print("enter number: ");
		int c=sc.nextInt();
		if(a==b){
			System.out.print(a );
			System.out.print(" and "+b);
			System.out.println(" are equal numbers");
		}
		else if(a==c){
			System.out.print(a);
			System.out.print(" and "+c);
			System.out.println(" are equal numbers");
		}
		else if(b==c){
			System.out.print(b);
			System.out.print(" and "+c);
			System.out.println(" are equal numbers");
		}
		else if(a<b && c<b){
			System.out.println("largest number is "+b);
		}
		else if(b<a && c<a){
			System.out.println("largest number is "+a);
		}
		else if(a<c && b<c){
			System.out.println("largest number is "+c);
		}
	}
}