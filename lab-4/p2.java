import java.util.Scanner;
public class p2{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("enter size of array: ");
		int n=sc.nextInt();
		int[] arr=new int[n];
		int sum=0;
		for(int i=0;i<n;i++){
			System.out.print("enter "+(n+1)+" element: ");
			arr[i]=sc.nextInt();
			sum=sum+arr[i];
		}
		double avg=sum/n;
		System.out.println(avg);
	}
}