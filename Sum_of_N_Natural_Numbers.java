package Java_Basic_Questions;

import java.util.Scanner;

public class Sum_of_N_Natural_Numbers {
	public static void main(String []args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the value of N");
		int n = sc.nextInt();
		int sum = 0;
		for(int i=1;i<=n;i++) {
			sum += i;
		}
		System.out.println("Sum of "+n+" Natural numbers : "+sum);
	}

}
