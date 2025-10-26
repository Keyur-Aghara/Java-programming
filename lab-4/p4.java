import java.util.Scanner;
public class p4{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("enter string: ");
		String n=sc.nextLine();
		int len=n.length();
		System.out.println("length= "+len);
		if(len%2==0){
			String half=n.substring(len/2);
			System.out.println(half);
		}
		else{
			String half=n.substring(len/2);
			System.out.println(half);
		}
	}
}