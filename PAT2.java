package h;
import java.util.Scanner;
public class PAT2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		//char ch=65;
		for(int i=1;i<=n;i++) {
			char ch=65;
			for(int j=1;j<=n;j++) {
				
				System.out.print(ch++);
			}
			System.out.println();
		}

	}

}
