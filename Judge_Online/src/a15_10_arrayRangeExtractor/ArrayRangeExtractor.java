package a15_10_arrayRangeExtractor;
import java.util.Scanner;

public class ArrayRangeExtractor {
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		String[] array = {"Iron Man", "Captain America", "Hulk", "Spider-Man", "Thor", "Black Widow", "Wolverine", "Deadpool", "Doctor Strange", "Black Panther"};
		
		//Pedimos rango inicial
		System.out.println("Enter from:");
		int from = scanner.nextInt();
		
		//Pedimos rango final
		System.out.println("Enter to:");
		int to = scanner.nextInt();
		
		//Creamos instancia
		ArrayRangeExtractor instancia = new ArrayRangeExtractor();
		String[] finalArray = instancia.extractRange(array, from, to);
		
		//Imprimimos resultado
		String resultat = "";
		for (int i = 0; i < finalArray.length; i++) {
			if (resultat.isEmpty()) {
				resultat = finalArray[i];
			} else {
				resultat += ", " + finalArray[i];
			}
		}
		System.out.printf("[%s]", resultat);
	}
	
	public String[] extractRange(String[] array, int from, int to) {
		//Si el valor de from (el inicial) es mas grande que el valor final
		if (from > to) {
			int temporal = from; //variable para recordar el valor de from
			from = to; //la variable inicial toma el valor mas pequeño
			to = temporal;
		}
		
		if (from < 0) { //Si el valor es inferior a 0, entonces le asignamos la primera posición
			from = 0;
		}
		
		if (to >= array.length) { //Si el valor es superior a 9 (la cantidad de elementos total del array) le asignamos la ultima posicion
			to = array.length - 1;
		}
		
		//Contamos el largo del array
		int largo = 0;
		for (int i = from; i <= to; i++) {
			largo++;
		}
		
		String[] finalArray = new String[largo];
		int posicio = 0;
		
		//Ahora anlizamos los elementos dentro
		for (int x = from; x <= to; x++) {
			finalArray[posicio] = array[x];
			posicio++; //sumamos una posicion pq los elementos del array van desde 0, no desde la posicion x (que es la de "from")
		}
		return finalArray;
	}
}
