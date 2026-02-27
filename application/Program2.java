package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Employee;

public class Program2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Locale.setDefault(Locale.US);
		
		Employee employee1;
		employee1 = new Employee();
		
		System.out.print("Name: ");
		employee1.name = sc.nextLine();
		System.out.print("Gross Salary: ");
		employee1.grossSalary = sc.nextDouble();
		System.out.print("Tax: ");
		employee1.tax = sc.nextDouble();
		
		System.out.println();
		System.out.println("Employee: " + employee1);
		System.out.println();
		System.out.print("Whinch percentage to increase salary? ");
		double porcentageUsuario = sc.nextDouble();
		employee1.increaseSalary(porcentageUsuario);
		System.out.println();
		System.out.println("Update data: " + employee1);
		
		sc.close();
	}

}
