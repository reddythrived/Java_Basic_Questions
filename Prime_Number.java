package Java_Basic_Questions;

import java.util.Scanner;

public class Prime_Number {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the value : ");
		int a = sc.nextInt();
		boolean prime = true;
		if(a==2 || a==3) {
			prime = true;
		}
		else if(a%2==0 && a<2) {
			prime = false;
		}
		for(int i=3;i<=(int)Math.sqrt(a);i+=2) {
			if(a%i==0) {
				prime = false;
			}
		}
		if(prime) {
			System.out.println("Prime Number");
		}
		else {
			System.out.println("Not Prime Number");
		}
	}

}
