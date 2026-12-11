package pruebas_examen;

public class Tax {
	public static final float TAX = 21.0f;
	public static float tax(float price) {
		return (price * TAX) / 100f;
	}
	
	public static float priceWithTax(float price) {
		float impost = (price * TAX) / 100f;
		return impost + price;
	}
	
	public static float getTaxFromPrice(float price) {
		float preuSenseIva = price - (price / 1.21f);
		return preuSenseIva;
	}
}
