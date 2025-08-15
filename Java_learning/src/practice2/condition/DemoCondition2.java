package practice2.condition;

import java.util.Scanner;

public class DemoCondition2 {

	public static void main(String[] args) {
		
		Scanner i = new Scanner (System.in);
		System.out.println("Enter the marks: "); 
		
		int marks = i.nextInt();
		
		if (marks >33) {
		System.out.println("Student is pass");
		}
		
		else {
			System.out.println("Studet is failed");
		}
			
		

	}

}
