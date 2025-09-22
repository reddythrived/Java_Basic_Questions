package Java_Basic_Questions;

import java.util.Scanner;

public class Largest_Of_Three {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter First Value : ");
		int a = sc.nextInt();
		System.out.println("Enter Second Value : ");
		int b = sc.nextInt();
		System.out.println("Enter Third Value : ");
		int c = sc.nextInt();
		if(a>b && a>c) {
			System.out.println("largest value : "+a);
		}
		else if(b>a && b>c) {
			System.out.println("largest value : "+b);
		}
		else if(c>a && c>b) {
			System.out.println("largest value : "+c);
		}
		else if(a==b && a>c) {
			System.out.println("Both first and second are equal and largest : "+a);
		}
		else if(a==c && a>b) {
			System.out.println("Both first and third are equal and largest : "+a);
		}
		else if(b==c && b>a) {
			System.out.println("Both second and third are equal and largest : "+b);
		}
		else {
			System.out.println("All are equal!");
		}
	}

}
