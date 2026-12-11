package a15_08_splitEvenOdd;
import java.util.Scanner;

public class SplitEvenOdd {
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		int[] array = {1, 47, 11, 32, -60, 91, -34, 56, 77, 120, 240, -25, 16, 33, 145, 256};
		
		System.out.println("Even? (enter true or false):");
		boolean evenOdd = scanner.nextBoolean();
		
		//Impresion conversion
		int[] arrayFinal = splitEvenOdd(array, evenOdd);
		String frase = "";
		for (int i = 0; i < arrayFinal.length; i++) {
			if (frase.isEmpty()) {
				frase = arrayFinal[i] + "";
			} else {
				frase = frase + ", " + arrayFinal[i];
			}
		}
		
		//Si quieren los pares
		if (evenOdd) {
			System.out.printf("Even numbers: [%s]", frase);
		//Si quieren los impares
		} else {
			System.out.printf("Odd numbers: [%s]", frase);
		}
		
	}
	
	public static int[] splitEvenOdd(int[] data, boolean isEven) {
		int[] arrayFinal;
		int allargada = 0;
		
		if (isEven) {
			//determinamos cuantos numeros pares hay para determinar su allargada
			for (int i = 0; i < data.length; i++) {
				if (data[i] % 2 == 0) {
					allargada++;
				}
			}
			
			arrayFinal = new int[allargada];
			int posicio = 0; //la posicion en la que se encuentre un parell no siempre es la misma que la del numero en el array
			
			for (int i = 0; i < data.length; i++) {
				if (data[i] % 2 == 0) {
					arrayFinal[posicio] = data[i];
					posicio++;
				}
			}
			return arrayFinal;
		
		} else {
			//determinamos cuantos numeros impares hay para determinar su allargada
			for (int i = 0; i < data.length; i++) {
				if (data[i] % 2 != 0) {
					allargada++;
				}
			}
			
			arrayFinal = new int[allargada];
			int posicio = 0; //la posicion en la que se encuentre un parell no siempre es la misma que la del numero en el array
			
			for (int i = 0; i < data.length; i++) {
				if (data[i] % 2 != 0) {
					arrayFinal[posicio] = data[i];
					posicio++;
				}
			}
			return arrayFinal;
		}
	}
}
