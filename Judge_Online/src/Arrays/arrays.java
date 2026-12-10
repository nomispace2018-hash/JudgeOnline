package Arrays;

public class arrays {
	public static void main(String [] args) {
		
		int num1 = 3;
		int num2 = 4;
		int num3 = 5;
		
		//Declarar un vector (tipus de instància, pot emmagatzemar més de una dada). Se leen comenzando desde 0.
		int [] nums = {3, 4, 5}; //--- declaració de la mida implícita (significa que sabemos que valores vamos a asignar)
		System.out.println(nums[0]); //imprimira el NUMERO 3
		System.out.println(nums[2]); //imprimira el NUMERO 5
		System.out.println(nums[3]); //DARA ERROR PORQUE NO HAY NINGUN VALOR CON POSICIÓN 3
		
		//Si queremos modificar el valor de un array
		nums[0] = 10; //hemos cambiado el valor del numero en la posición 0 (es decir, el numeor que antes era 3 ahora es 10)
		
		//Podemos saber la longitud (cantidad de valores) de un array
		System.out.println("Allargada: " + nums.length); //sin parentesis en el ".length()".
		
		//Si queremos sumar todos los elementos de un array
		int suma = 0;
		for (int i = 0; i < nums.length; i++) {
			suma += nums[i];
		}
		
		String[] cadenes;
		cadenes = new String[3]; //--- declaració explícita (significa que no sabemos que valores guardar todavia, pero sabemos que queremos guardar 3 valores de tipo string, entonces indicamos "3").
		cadenes[0] = "hola"; //aqui ya le asignamos un valor al array para la posición 0
		
		//Podemos juntar cadenas
		String cadena = "";
		for (int i = 0; i < cadenes.length; i++) {
			cadena = cadenes[i];
		}
		System.out.println(cadena);
		
		int[] nums2;
		nums2 = new int[100]; //--- declaració epxlícita. la variable "nums2" guardara 100 veces el numero 0 porque esperará a que nosotros introduzcamos algun valor en esas 100 posiciones.
	}
	
	
	
	
	/* EJEMPLO: Dado un numero y un vector de enteros, devuele la posición que ocupa el numero en el vector
	· -1 si no existe
	· "num" es el numero a buscar
	· "nums" es el vector de números (la lista de elementos, el ARRAY) */
	public static int indexOf(int num, int[] nums) {
		boolean trobat = false;
		int posicio = -1;
		
		for (int i = 0; i < nums.length; i++) {
			if (nums[i] == num) {
				posicio = i;
				break; //rompemos el bucle
			}
		}
		
		return posicio; //devolvemos la posición
	}
}
