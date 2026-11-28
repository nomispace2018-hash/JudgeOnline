package a14_04_integerCalculator;
import java.util.Scanner;

public class IntegerCalculator {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		//PEDIMOS NUMEROS
		System.out.println("Enter the first number:");
		int firstNumber = scanner.nextInt();
		
		System.out.println("Enter the second number:");
		int secondNumber = scanner.nextInt();
		
		
		//ADD
		int suma = add(firstNumber, secondNumber);
		System.out.println("Add = " + suma);
		
		
		//SUBSTRACT
		int subtract = subtract(firstNumber, secondNumber);
		System.out.println("Subtract = " + subtract);
		
		
		//MULTIPLY
		int multiply = multiply(firstNumber, secondNumber);
		System.out.println("Multiply = " + multiply);
		
		
		//DIVIDE
		int divide = divide(firstNumber, secondNumber);
		System.out.println("Divide = " + divide);
		
		
		//MODULO
		int modulo = modulo(firstNumber, secondNumber);
		System.out.println("Modulo = " + modulo);
		
		
		//POWER
		double power = power(firstNumber, secondNumber);
		System.out.println("Power = " + power);
		

		//MINIMUM
		int min = minimum(firstNumber, secondNumber);
		System.out.println("Minimum = " + min);
		
		
		//MAXIMUM
		int max = maximum(firstNumber, secondNumber);
		System.out.println("Maximum = " + max);
	}
	
	public static int add(int x, int y) { //"ADD" es el nombre de la variable que devolvera el resultado de la suma, "x" e "y" son las variables/parametros que guardaran el valor que les demos al mencionar la variable "ADD" y se usaran dentro del metodo "ADD" para calcular la suma que hemos puesto
		return x + y; 
	}
	
	public static int subtract(int x, int y) {
		return x - y;
	}
	
	public static int multiply(int x, int y) {
		return x * y;
	}
	
	public static int divide(int x, int y) {
		return x / y;
	}
	
	public static int modulo(int x, int y) {
		return x % y;
	}
	
	public static double power(int x, int y) {
		double power = Math.pow(x, y);
		return power;
	}
	
	public static int minimum(int x, int y) {
		int min = Math.min(x, y);
		return min;
	}
	
	public static int maximum(int x, int y) {
		int max = Math.max(x, y);
		return max;
	}

}
