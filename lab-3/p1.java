import java.util.Scanner;
public class p1{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter marks of 5 subject out of 100: ");
		int a=sc.nextInt();
		int b=sc.nextInt();
		int c=sc.nextInt();
		int d=sc.nextInt();
		int e=sc.nextInt();
		int result=((a+b+c+d+e)/500)*100;
		if(result<=40){
			System.out.println("Fail");
		}
		else if(result>40 && result<=49){
			System.out.println("Third division");
		}
		else if(result>=50 && result<=59){
			System.out.println("Second division");
		}
		else{
			System.out.println("First division");
		}
	}
}