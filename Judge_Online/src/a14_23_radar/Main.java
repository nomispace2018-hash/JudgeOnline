package a14_23_radar;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		//Pedimos distancia
		System.out.println("Enter distance in meters:");
		int distance = scanner.nextInt();
		
		//Pedimos duracion
		System.out.println("Enter duration in seconds:");
		int duration = scanner.nextInt();
		
		//Pedimos velocidad maxima permitida
		System.out.println("Enter Max permitted speed:");
		int maxPermittedSpeed = scanner.nextInt();
		
		//Creamos instancias
		Radar resultats = new Radar();
		float velocity = resultats.speed(distance, duration);
		float fine = resultats.fine(distance, duration, maxPermittedSpeed);
		byte points = resultats.points(distance, duration, maxPermittedSpeed);
		
		//Imprimimos resultados
		System.out.printf("Average speed: %.2f%n", velocity);
		System.out.println("Fine: " + fine);
		System.out.print("Points: " + points);
		
	}
}
