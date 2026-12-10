package a14_21_aeroplane;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		//Pedimos distancia
		System.out.println("Enter distance in Km:");
		int distance = scanner.nextInt();
		
		//Pedimos velocidad
		System.out.println("Enter speed in Km/h:");
		int speed = scanner.nextInt();
		
		//Creamos instancia
		Aeroplane tempsVol = new Aeroplane(); //se llamara aeroplane porque hace referencia a la clase con la que queremos conectarle un metodo (en este caso, "Aeroplane").
		String resultat = tempsVol.flightTime(distance, speed); 
		System.out.println("Time: " + resultat);
	}
}
