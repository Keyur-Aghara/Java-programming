import java.util.Scanner;
public class p8{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("enter starting number: ");
		int a=sc.nextInt();
		System.out.print("enter ending number: ");
		int b=sc.nextInt();
		int count=0;
		if(a==1){
			a=2;
		}
		if(a>=b){
			int temp=a;
			a=b;
			b=temp;
		}
		for(int i=a;i<=b;i++){
			for(int j=2;j<i;j++){
				if(i%j==0){
					count++;
				}
			}
			if(count==0){
				System.out.print(i+" ");
			}
			count=0;
		}
			
	}
}