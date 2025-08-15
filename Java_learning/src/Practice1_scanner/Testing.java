package Practice1_scanner;

import java.util.Scanner;

public class Testing {
	
	public static void main(String[] args) {
		System.out.println("Hello Arshad!");
		
		float a = 5f;
		float b = 10f;
		
		Scanner name = new Scanner (System.in);
		System.out.println("Enter the length: ");
				float length = name.nextFloat();
		System.out.println("Enter the breadth: ");
				float breadth = name.nextFloat();
				float area = length * breadth + a+b;
				System.out.println("Area of the area is: " + area);
				
	}

}
