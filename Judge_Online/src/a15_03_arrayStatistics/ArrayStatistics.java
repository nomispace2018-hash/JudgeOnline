package a15_03_arrayStatistics;
import java.util.Scanner;

public class ArrayStatistics {
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		//Pedimos items
		System.out.println("Enter number of items (greater than 0):");
		int items = scanner.nextInt();
		
		//Si introducen items iguales o emnores de 0
		while (items <= 0) {
			System.out.println("Enter number of items (greater than 0):");
			items = scanner.nextInt();
		}
		
		//Creamos el array
		double[] numeros = new double[items];
		
		for (int i = 0; i < items; i++) {
			System.out.printf("Enter number [%d]:%n", i);
			numeros[i] = scanner.nextDouble();
		}
		
		//Imprimimos resultados
		System.out.println("Sum array = " + sumArray(numeros));
		System.out.println("Mean value = " + meanArray(numeros));
		System.out.println("Max value = " + maxValueArray(numeros));
		System.out.println("Min value = " + minValueArray(numeros));
		
	}
	
	public static double sumArray(double[] x) {
		double suma = 0;
		for (int i = 0; i < x.length; i++) {
			suma = suma + x[i];
		}
		return suma;
	}
	
	public static double meanArray(double[] x) {
		return sumArray(x) / x.length;
	}
	
	public static double maxValueArray(double[] x) {
		double max = x[0]; //le asignamos el primer valor siempre
		for (int y = 1; y < x.length; y++) {
			if (x[y] >= max) {
				max = x[y];
			}
		}
		return max;
	}
	
	public static double minValueArray(double[] x) {
		double min = x[0];
		for (int y = 1; y < x.length; y++) {
			if (x[y] <= min) {
				min = x[y];
			}
		}
		return min;
	}	
}
