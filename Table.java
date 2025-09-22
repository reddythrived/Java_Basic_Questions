package Java_Basic_Questions;

import java.util.Scanner;

public class Table {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number : ");
		int a = sc.nextInt();
		for(int i=1;i<=10;i++) {
			int product = a*i;
			System.out.println(a+" * "+i+" = "+product);
		}
	}

}
