package pruebas_examen;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("1. Calculate tax from price");
		System.out.println("2. Calculate price with tax");
		System.out.println("3. Get tax from a price");
		//pedimos opcion
		System.out.println("Option:");
		int option = scanner.nextInt();
		
		//entra un precio
		System.out.println("Enter the price:");
		float price = scanner.nextFloat();
		
		if (option == 1) {
			float tax = Tax.tax(price);
			System.out.printf("Tax for %.2f is %.2f", price, tax);
		} else if (option == 2) {
			float priceTax = Tax.priceWithTax(price);
			System.out.printf("Price with tax: %.2f", priceTax);
		} else {
			float getTaxFromPrice = Tax.getTaxFromPrice(price);
			System.out.printf("Tax included in %.2f is %.2f", price, getTaxFromPrice);
		}
	}
}