package a14_03_numberCheck3;
import java.util.Scanner;

public class NumberCheck3 {
	//Para poder usar el scanner en todos los metodos, lo ponemos fuera del "public static void main(String[] args)"
    public static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
    	    	
    	//Pedimos un numero
        int number = askNumber("Enter number:"); //imprimira por pantalla el texto "enter number" y esperara una entrada/valor de tipo "int" gracias al (scanner.nextInt que hay en el bloque "askNumber")
        
        //Imprimimos mensaje por pantalla
        printMessage("NUMBER ANALYSIS PROGRAM"); //este es el argumento/valor que le pasamos al metodo "printMessage"
        
        //Mostrar numero por consola
        printNumber(number);
        
        //Comprovar si es parell o senar
        String evenOdd = checkEvenOdd(number);
        if (evenOdd.equals("even")) {
        	printMessage("The number is even");
        } else {
        	printMessage("The number is odd");
        }
        
        //Comprovar si es positivo/negativo
        String checkSign = checkSign(number);
        if (checkSign.equals("positive")) {
        	printMessage("The number is positive");
        } else if (checkSign.equals("negative")) {
        	printMessage("The number is negative");
        } else {
        	printMessage("The number is zero");
        }
        
        //Comprovamos cantidad de digitos
        int digitos = checkDigits(number);
        
        if (digitos == 1) {
        	printMessage("The number has 1 digit");
        } else {
        	printMessage("The number has " + digitos + " digits");
        }
        
        //Es primo o no?
        boolean prime = checkPrime(number);
        
        if (prime) {
        	printMessage("The number is a Prime number");
        } else {
        	printMessage("The number is not a Prime number");
        }
        
        //Finalizar programa
        printMessage("END OF PROGRAM");
    }
    
    

    public static void printMessage(String text) { //WString text" es el parametro del metodo printMessage, significa que "printMessage" almacena como valor una string, y dentro del "public static void main" nosotros le damos un valor string (el que pone "NUMBER ANALYSIS PROGRAM"). ¡¡¡ "VOID" indica que no devuelve NINGUN VALOR!!! 
    	System.out.println(text); //imprimiremos el valor que le dimos en el "public static void main"
    }

    public static int askNumber(String text) { //"String text" almacena el valor que le dimos en el main ("enter number") / "int" indica que devolvera un numero por pantalla (en este caso, el que habra en "number")
        System.out.println(text); //aqui mostramos el valor del parametro "string text"
        int pedirNumero = scanner.nextInt();
        return pedirNumero;
    }

    public static void printNumber(int number) {
        System.out.println("Number: " + number);
    }

    public static String checkEvenOdd(int number) { //Con el "string" devuelve un valor de tipo STRING, pero el "int number" significa que le hemos de dar valores de tipo INT.
        if (number % 2 == 0) {
        	return "even";
        } else {
        	return "odd";
        }
    }

     public static String checkSign(int number) {
        if (number > 0) {
        	return "positive";
        } else if (number < 0) {
        	return "negative";
        } else {
        	return "zero";
        }
    }

    public static int checkDigits(int number) {
        String numberStr = String.valueOf(Math.abs(number));
        int largo = numberStr.length();
        
        return largo;
    }

    public static boolean checkPrime(int number) {
    	boolean prime = false;
    	if (number <= 1) { //si el numero es inferior a 1, pues es falso
    	    return prime;
    	}
    	
    	int contadorDivisores = 0;
        
        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                contadorDivisores++;
            }
        }
        
        if (contadorDivisores == 2) {
            prime = true;
            return prime;
        } else {
        	return prime;
        }
    } 

}