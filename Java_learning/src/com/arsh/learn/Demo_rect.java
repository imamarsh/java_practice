package com.arsh.learn;

import java.util.Scanner;

public class Demo_rect {

	public static void main(String[] args) {

//		Scanner sc = new Scanner(System.in);
//		float l = sc.nextFloat();
//		float b = sc.nextFloat();
//		area = float;
//		System.out.println(area);
		
		Scanner demo = new Scanner(System.in);
		System.out.print("Enter side of square: ");
		float side = demo.nextFloat();
		float area = side * side;
		System.out.println("Area of square is: " + area);
	}

}
