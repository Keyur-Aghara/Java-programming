import java.util.Scanner;
public class p1{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("enter string: ");
		String n=sc.nextLine();
		int vowel=0;
		int consonant=0;
		String line=n.toLowerCase();
		for(int i=0;i<line.length();i++){
			char ch=line.charAt(i);
			if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u'){
				vowel++;
			}
			else if(ch>='a' && ch<='z'){
				consonant++;
			}
		}
		System.out.println("vowel="+vowel+" "+"consonant="+consonant);
	}
}