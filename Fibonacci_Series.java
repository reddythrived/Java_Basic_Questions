package Java_Basic_Questions;

import java.util.Scanner;

public class Fibonacci_Series {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the range : ");
		int n = sc.nextInt();
		int fib1 = 0;
		int fib2 = 1;
		System.out.print(fib1+","+fib2);
		for(int i=1;i<=n;i++) {
			int fib3 = fib1+fib2;
			if(fib3<=n) {
				fib1 = fib2;
				fib2 = fib3;
				System.out.print(","+fib3);
			}
		}
	}

}
