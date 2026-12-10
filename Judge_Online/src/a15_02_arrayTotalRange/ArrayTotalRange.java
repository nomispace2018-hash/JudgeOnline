package a15_02_arrayTotalRange;
import java.util.Scanner;

public class ArrayTotalRange {
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		int[] numeros = {25, 32, 10, 27, 65, 21, 12, 33, 54};
		
		//Pedimos valor inicial
		System.out.println("Enter the first element:");
		int firstElement = scanner.nextInt();
		
		//Pedimos valor final
		System.out.println("Enter the last element:");
		int lastElement = scanner.nextInt();
		
		if ((firstElement < 0 || firstElement >= numeros.length) && (lastElement < 0 || lastElement >= numeros.length)) {
			System.out.println("First element is out of range.");
			System.out.println("Last element is out of range.");
		
		} else if (firstElement < 0 || firstElement >= numeros.length) {
			System.out.println("First element is out of range.");
			
		} else if (lastElement < 0 || lastElement >= numeros.length) {
			System.out.println("Last element is out of range.");
			
		} else {
			String cadena = "";
			int suma = 0;
			
			for (int i = firstElement; i <= lastElement; i++) {
				if (cadena.isEmpty()) {
					cadena += numeros[i];
				} else {
					cadena = cadena + ", " + numeros[i];
				}
				
				suma += numeros[i];
			}
			
			//Imprimimir resultados
			System.out.println("Range values: " + cadena);
			System.out.println("Total: " + suma);
		}
	}
}
