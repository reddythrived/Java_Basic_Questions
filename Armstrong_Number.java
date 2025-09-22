package Java_Basic_Questions;

import java.util.Scanner;

public class Armstrong_Number {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number : ");
		int a = sc.nextInt();
		int c = a;
		int sum = 0;
		int length = String.valueOf(a).length();
		while(a>0) {
			int b = a%10;
			sum += Math.pow(b, length);
			a /= 10;
			
		}
		if(c==sum) {
			System.out.println("Armstrong number");
		}
		else {
			System.out.println("Not Armstrong number");
		}
		
	}

}
