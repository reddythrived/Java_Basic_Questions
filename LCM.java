package Java_Basic_Questions;

import java.util.Scanner;

public class LCM {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the first number : ");
		int a = sc.nextInt();
		System.out.println("Enter the second number : ");
		int b = sc.nextInt();
		int lcm = a*b;
		while(b!=0) {
			int temp = b;
			b = a % b;
			a = temp;
		}
		lcm = lcm/a;
		System.out.println("LCM : "+lcm);
	}

}
