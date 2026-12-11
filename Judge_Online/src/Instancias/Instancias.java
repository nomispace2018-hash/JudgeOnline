package Instancias;
import java.util.Scanner;

public class Instancias {
	//Futbol americà
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Introdueix nom jugador:");
		String nom = scanner.nextLine();
		
		System.out.println("Introdueix dorsal jugador:");
		int dorsal = scanner.nextInt();
		
		//Un metodo estatico es un metodo que pertenece a una clase en especifico y se ejecutan en nuestra clase (character.toUpperCase -> el "Character." es la clase y "toUpperCase" es el metodo dentro de la clase).
		//Una instancia es una variable a la que le podemos asignar tantos metodos como queramos. Las instancias guardan el resultado del metodo que le pasamos con los valores que le asignamos.
		
		// ---
		
		//Hay diferentes formas de mencionar un método:
		//1. Mencionando la CLASE, es decir -> "Jugador.mostrarJugador".
		//2. Mencionando una INSTANCIA, es decir, creamos una instancia y luego a esta instancia le asignamos como valor el metodo que queremos usar.
		
		//Crear instancia
		Instancias conferenciaEst = new Instancias(); //esta variable puede ejecutar todos los metodos 
		conferenciaEst.mostrarJugador(nom, dorsal);
		
		//Sin instancia
		//mostrarJugador(nom, dorsal);
	}
	
	public void mostrarJugador(String nom, int dorsal) { //Quitamos el "static"
		System.out.println("Jugador " + nom + " " + dorsal);
	}

}
