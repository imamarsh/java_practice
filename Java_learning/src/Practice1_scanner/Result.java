package Practice1_scanner;

import java.util.Scanner;

public class Result {

	public static void main(String[] args) {

		System.out.println("This is the result");
		
		Scanner sc = new Scanner (System.in);
		
		System.out.println("Enter marks for English: ");
		int English = sc.nextInt();
		System.out.println("Enter marks for Hindi: ");
		int Hindi = sc.nextInt();
		System.out.println("Enter marks for Maths: ");
		int Maths = sc.nextInt();
		System.out.println("Enter marks for Science: ");
		int Science = sc.nextInt();
		System.out.println("Enter marks for SSt: ");
		int SSt = sc.nextInt();
		
		int Total = English + Hindi + Maths + Science + SSt;
		int div = Total/500;
		int Percent = div*100;
		
		System.out.println("Total marks obtained by student is : " + Total);
		System.out.println("Student has scored" + Percent);
	}

}
