package a14_08_tax2;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		//Pedimos opciones
		System.out.println("1. Calculate tax from price");
		System.out.println("2. Calculate price with tax");
		System.out.println("3. Get tax from a price");
		System.out.println("Option:");
		int option = scanner.nextInt();
		
		//Pedimos precio
		System.out.println("Enter the price:");
		float price = scanner.nextFloat();
		
		if (option == 1) {
			float taxa = Tax.tax(price);
			System.out.printf("Tax for %.2f is %.2f", price, taxa);
		} else if (option == 2) {
			float preuAmbTaxa = Tax.priceWithTax(price);
			System.out.printf("Price with tax: %.2f", preuAmbTaxa);
		} else {
			float taxaFinal = Tax.getTaxFromPrice(price);
			System.out.printf("Tax included in %.2f is %.2f", price, taxaFinal);
		}
	}
}
