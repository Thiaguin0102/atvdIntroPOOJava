package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Student;

public class Program3 {
	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		Student student1;
		student1 = new Student();
		
		System.out.print("Name: ");
		student1.name = sc.nextLine();
		System.out.print("Note 1: ");
		student1.note1 = sc.nextDouble();
		System.out.print("Note 2: ");
		student1.note2 = sc.nextDouble();
		System.out.print("Note 3: ");
		student1.note3 = sc.nextDouble();
		
		double noteFinally = student1.finalGrade();
		
		System.out.println();
		System.out.printf("Final Grade: %.2f%n", noteFinally);
		
		if (noteFinally >= 60) {
			System.out.println("PASS");
		}else {
			System.out.println("FAILED");
			System.out.printf("MISSING %.2f POINTS", 60.00-noteFinally);
		}
		
		sc.close();
	}
}
