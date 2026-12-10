package a15_05_countValuesInArray;
import java.util.Scanner;

public class CountValuesInArray {
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		//Pedimos 10 veces algun numero
		double[] numeros = new double[10]; //ARRAY
		for (int i = 0; i < numeros.length; i++) {
			System.out.printf("Enter number [%d]:%n", i);
			numeros[i] = scanner.nextDouble();
		}
		
		//Pedimos numero a buscar
		System.out.println("Number to search:");
		double search = scanner.nextDouble();
		
		//Imprimimimos resultados
		System.out.printf("%.1f appears %d times", search, countValues(numeros, search));
		
	}
	
	public static int countValues(double[] array, double value) {
		int encontrats = 0;
		//Analizamos si el numero que buscan sale en el array
		for (int y = 0; y < array.length; y++) {
			if (value == array[y]) {
				encontrats++;
			}
		}
		return encontrats;
	}
}
