package pruebas_examen;
import java.util.Scanner;
public class MultiplesFinder {
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		int[] array = {1, 47, 11, 32, -60, 91, -34, 56, 77, 120, 240, -25, 16, 33, 145, 256};
		
		//Pedimos que tipo de numeros quieren ver
		System.out.println("Even? (enter true or false):");
		boolean evenOdd = scanner.nextBoolean();
		
		//Imprimimos resultados
		int[] finalArray = splitEvenOdd(array, evenOdd);
		String resultat = "";
		for (int i = 0; i < finalArray.length; i++) {
			if (resultat.isEmpty()) {
				resultat = finalArray[i] + "";
			} else {
				resultat += ", " + finalArray[i];
			}
		}
		System.out.printf("Even numbers: [%s]", resultat);
		
	}
	
	public static int[] splitEvenOdd(int[] data, boolean isEven) {
		//Variables
		int largo = 0;
		int posicio = 0;
		int[] arrayFinal;
		if (isEven) {
			//calculamos el largo
			for (int i = 0; i < data.length; i++) {
				if (data[i] % 2 == 0) {
					largo++;
				}
			}
			
			arrayFinal = new int[largo];
			
			for (int x = 0; x < data.length; x++) {
				if (data[x] % 2 == 0) {
					arrayFinal[posicio] = data[x];
					posicio++;
				}
			}
			return arrayFinal;
		} else {
			for (int i = 0; i < data .length; i++) {
				if (data[i] % 2 != 0) {
					largo++;
				}
			}
			arrayFinal = new int[largo];
				
			for (int x = 0; x < data.length; x++) {
				if (data[x] % 2 != 0) {
					arrayFinal[posicio] = data[x];
					posicio++;
				}
			}
			return arrayFinal;
		}
	}
}