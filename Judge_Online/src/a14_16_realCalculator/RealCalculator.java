package a14_16_realCalculator;
import java.util.Scanner;

public class RealCalculator {
	//Inici
	public static void main(String [] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		//pedimos numeros
		System.out.println("Enter the first number:");
		double x = scanner.nextDouble();
		
		System.out.println("Enter the second number:");
		double y = scanner.nextDouble();
		
		//creamos instancia
		RealCalculator valors = new RealCalculator();
		
		//imprimimos
		System.out.printf("Add = %.4f%n", Math.round(valors.add(x, y) * 10000.0) / 10000.0);
		System.out.printf("Subtract = %.4f%n", Math.round(valors.subtract(x, y) * 10000.0) / 10000.0);
		System.out.printf("Multiply = %.4f%n", Math.round(valors.multiply(x, y) * 10000.0) / 10000.0);
		System.out.printf("Divide = %.4f%n", Math.round(valors.divide(x, y) * 10000.0) / 10000.0);
		System.out.printf("Power = %.4f%n", Math.round(valors.power(x, y) * 10000.0) / 10000.0);
		System.out.println("Minimum = " + valors.minimum(x, y));
		System.out.println("Maximum = " + valors.maximum(x, y));
	}
	
	//Métodes
	public double add(double x, double y) {
		return x + y;
	}
	
	public double subtract(double x, double y) {
		return x - y;
	}
	
	public double multiply(double x, double y) {
		return x * y;
	}
	
	public double divide(double x, double y) {
		return x / y;
	}
	
	public double power(double x, double y) {
		double resultat = Math.pow(x, y);
		return resultat;
	}
	
	public double minimum(double x, double y) {
		double min = Math.min(x, y);
		return min;
	}
	
	public double maximum(double x, double y) {
		double max = Math.max(x, y);
		return max;
	}
	
}
