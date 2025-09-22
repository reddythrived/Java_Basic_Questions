package Java_Basic_Questions;

import java.util.Scanner;

public class Largest_Of_Two {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter first value : ");
		int a = sc.nextInt();
		System.out.println("Enter second value : ");
		int b = sc.nextInt();
		if(a>b) {
			System.out.println("First value is large : "+a);
		}
		else if(a<b) {
			System.out.println("Second value is large : "+b);
		}
		else {
			System.out.println("Both are equal : "+a);
		}
	}

}
