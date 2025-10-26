import java.util.Scanner;
public class p3{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("enter size of array: ");
		int n=sc.nextInt();
		int[] a=new int[n];
		for(int i=0;i<n;i++){
			System.out.print("enter "+(i+1)+" element: ");
			a[i]=sc.nextInt();
		}
		for(int i=(n-1);i!=-1;i--){
			System.out.print(a[i]+" ");
		}
	}
}