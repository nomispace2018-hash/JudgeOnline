package a14_08_tax2;

public class Tax {
		
	//Variabla "tax" per a utilitzar en els altres metodes
	public static final float TAX = 21.0f;
	
	public static float tax(float price) {
		return price * (TAX / 100.0f);
	}
	
	public static float priceWithTax(float price) {
		float preuAmbTaxes = price + (price * (TAX / 100.0f));
		return preuAmbTaxes;
	}
	
	public static float getTaxFromPrice(float price) {
		float preuSenseTaxes = price / (1.0f + (TAX / 100.0f));
		float taxaFinal = price - preuSenseTaxes;
		return taxaFinal;
	}
	
	
}
