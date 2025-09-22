package Java_Basic_Questions;

import java.util.Scanner;

public class Prime_Number_until_N {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the value of n");
		int n = sc.nextInt();
		for(int i=2;i<=n;i++) {
			boolean isprime = true;
			
			for(int j=2;j<=i/2;j++) {
				if(i%j == 0) {
					isprime = false;
					break;
				}
			}
			if(isprime) {
				System.out.print(i+" ");
			}
		}
	}

}
