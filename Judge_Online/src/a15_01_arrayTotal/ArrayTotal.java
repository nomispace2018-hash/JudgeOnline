package a15_01_arrayTotal;

public class ArrayTotal {
	public static void main(String[] args) {
		int[] numeros = {5, 8, 12, 20, 7, 15, 32, 125, 555};
		
		//recorremos
		String cadena = "";
		int suma = 0;
		for (int i = 0; i < numeros.length; i++) {
			if (cadena.isEmpty()) {
				cadena += numeros[i];
			} else {
				cadena = cadena + ", " + numeros[i];
			}
			
			suma += numeros[i];
		}
		
		System.out.println("Array values: " + cadena);
		System.out.println("Total: " + suma);
	}

}
