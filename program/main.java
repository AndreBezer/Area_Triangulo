package program;

import java.util.Locale;
import java.util.Scanner;

import entities.Triangle;

public class main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		Locale.setDefault(Locale.US);
		
		Triangle x, y; // Criação das variaveis no tipo Triangle
		
		// Instanciando as variaveis x e y
		x = new Triangle();
		y = new Triangle();
		
		System.out.print("Digite o valor do triangulo A: ");
		x.A = sc.nextDouble();
		x.B = sc.nextDouble();
		x.C = sc.nextDouble();
		
		Double T1 = area(x.A, x.B, x.C);

		System.out.print("Digite o valor do triangulo B: ");
		y.A = sc.nextDouble();
		y.B = sc.nextDouble();
		y.C = sc.nextDouble();
		
		Double T2 = area(x.A, x.B, x.C);

		System.out.printf("Triangle A area: %.4f%n", T1);
		System.out.printf("Triangle B area: %.4f%n",  T2);
		
		if (T1 > T2) {
			System.out.println("Large area: T1");
		}
		
		else {
			System.out.println("Large area: T2");
		}
		
		sc.close();
	}
	
	public static Double area(Double x, Double y, Double z) {
		Double p = (x+y+z)/2;
		return Math.sqrt(p * (p-x) * (p-y) * (p-z));
	}

}
