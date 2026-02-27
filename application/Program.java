package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Rectangle;

public class Program {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Locale.setDefault(Locale.US);
		
		Rectangle rectangle1;
		rectangle1 = new Rectangle();
		
		System.out.println("Enter the width and heigth of rectangle: ");
		rectangle1.width = sc.nextDouble();
		rectangle1.heigth = sc.nextDouble();
		
		System.out.printf("AREA: %.2f%n", rectangle1.area());
		System.out.printf("Perimeter: %.2f%n", rectangle1.perimeter());
		System.out.printf("Diagonal: %.2f%n", rectangle1.diagonal());
		
		sc.close();
		
	}
}
