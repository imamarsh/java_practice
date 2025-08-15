package practice2.condition;

import java.util.Scanner;

public class Condition3 {

	public static void main(String[] args) {
		
		
		Scanner sc = new Scanner(System.in);
		System.out.println("The current temperature is: ");
		
		int temp = sc.nextInt();
		
		if (temp<4) {
			System.out.println("It will be cold");
		}
		else {
			System.out.println("The temperature is normal");
		}

	}

}
