package Java_Basic_Questions;

import java.util.Scanner;

public class Palindrome_number {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number");
		int a = sc.nextInt();
		int b = a;
		int c = 0;
		while(b>0) {
			int d = b%10;
			c = c*10+d;
			b /= 10;
		}
		if(a==c) {
			System.out.println("Palindrome Number");
		}
		else {
			System.out.println("Not Palindrome Number");
		}
	}

}
