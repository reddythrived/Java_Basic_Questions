package Java_Basic_Questions;

import java.util.Scanner;

public class A_Z {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter C for Capital Alphabets (or) S for Small Alphabets :");
		String type = sc.next().toLowerCase();
		if(type.equals("c")) {
			for(char ch='A';ch<='Z';ch++) {
				System.out.print(ch+" ");
			}
		}
		else if(type.equals("s")) {
			for(char ch='a';ch<='z';ch++) {
				System.out.print(ch+" ");
			}
		}
		else {
			System.out.println("Invalid!");
		}
		
	}

}
