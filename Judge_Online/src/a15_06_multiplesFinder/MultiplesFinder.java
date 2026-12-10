package a15_06_multiplesFinder;
import java.util.Scanner;

public class MultiplesFinder {
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		//Pedimos cantidad de elementos del array
		System.out.println("Enter number of items (greater than 0):");
		int items = scanner.nextInt();
		
		while (items <= 0) {
			System.out.println("Enter number of items (greater than 0):");
			items = scanner.nextInt();
		}
		
		int[] array = new int[items]; //actualizamos el largo
		
		//Pedimos numeros
		for (int i = 0; i < array.length; i++) {
			System.out.printf("Enter number [%d]:%n", i);
			array[i] = scanner.nextInt();
		}
		
		//Pedimos numero para encontrar sus multiplos
		System.out.println("Enter the number to find multiples of:");
		int number = scanner.nextInt();
		
		//Mostramos resultados
		int[] resultado = multiplesFinder(array, number);
		System.out.print("[");
		for (int i = 0; i < resultado.length; i++) {
			System.out.print(resultado[i]);
			if (i < resultado.length - 1) {
				System.out.print(", ");
			}
		}
		System.out.println("]");
	}
	
	//Metodo para encontrar los multiplos de un numero
	public static int[] multiplesFinder(int[] array, int multiple) {
		int suma = 0;
		for (int y = 0; y < array.length; y++) {
			if (array[y] % multiple == 0) {
				suma++; //calculamos cuantos multiplos hay
			}
		}
		
		int[] multiples = new int[suma];
		int index = 0;
		for (int z = 0; z < array.length; z++) {
			if (array[z] % multiple == 0) {
				multiples[index] = array[z];
				index++; //esto es necesario poruqe si encontramos un numero multiplo que esta en una posición que en el largo de nuestro array "multiples" no existe, entonces nos dara error
			}
		}
		
		return multiples;
	}
}
