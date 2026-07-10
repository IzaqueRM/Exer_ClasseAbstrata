package application;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import entities.Company;
import entities.Individual;
import entities.TaxPayer;

public class Program {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		List<TaxPayer> list = new ArrayList<>();
		
		System.out.print("Enter the number of tax payers: ");
		int n = sc.nextInt();
		
		for (int i=1; i<=n; i++) {
			System.out.println("Tax payer #" + i + " data:");
			System.out.print("Individual or company (i/c)? ");
			char indOrComp = sc.next().charAt(0);
			System.out.print("Name: ");
			sc.nextLine();
			String name = sc.nextLine();
			System.out.print("Anual income: ");
			double anualIn = sc.nextDouble();
			
			if (indOrComp == 'i') {
				System.out.print("Health expenditures: ");
				double healthExp = sc.nextDouble();
				list.add(new Individual(name, anualIn, healthExp));
			}
			else {
				System.out.print("Number of employees: ");
				int numberEmp = sc.nextInt();
				list.add(new Company(name,  anualIn, numberEmp));
			}
			
		}
		double sum = 0.0;
		System.out.println();
		System.out.println("TAXES PAID: ");
		for (TaxPayer taxP : list) {
			System.out.println(taxP.getName() + ": $ " + String.format("%.2f", taxP.tax()));
			sum = sum + taxP.tax();
		}
		
		System.out.println();
		System.out.println("TOTAL TAXES: $ " + String.format("%.2f", sum));
		
		sc.close();
	}
}
