package a14_19_carRegistration;
import java.util.Scanner;

public class CarRegistration {
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		//Pedimos matricula
		System.out.println("Enter car registration:");
		String carRegistration = scanner.nextLine();
		
		//Creamos instancia
		CarRegistration matricula = new CarRegistration();
		boolean valid = matricula.isValid(carRegistration);
		
		if (!valid) {
			System.out.println("NOT VALID");
		} else {
			System.out.println("VALID");
		}
	}
	
	public boolean isValid(String str) {
		String prohibides = "AEIOUÑQC";
		
		boolean continuar = true;
		
		//Si la matricula tiene exactamente 7 caracteres
		if (str.length() == 7) {
			//Analizamos caracteres en la matricula introducida
			for (int i = 0; i < str.length(); i++) {
				char caracter = str.charAt(i);
				
				if (i <= 3) {
					//Si el caracter es un digito y esta entre 0 y 9 (un char que guarda un valor siempre estara entre un 0 o 9 (un 10 tiene 2 dígitos))
					if (caracter >= '0' && caracter <= '9') {
						continue; //analizamos siguiente digito
					} else { //si no es un digito
						continuar = false;			
					}
				} else if (i > 3) {
					//Si el caracter es una letra (podemos usar "Character.isLetter()" pero este metodo registra letras de todos los alfabetos, si queremos solo analizar las que vayan de la A a la Z, podemos hacerlo comparando como si fuera un rango de numeros ya que "character" lo admite!
					if (Character.toUpperCase(caracter) >= 'A' && Character.toUpperCase(caracter) <= 'Z') {
						//Comparamos por cada vocal prohibida
						for (int x = 0; x < prohibides.length(); x++) {
							char lletra = prohibides.charAt(x);
							
							if (Character.toUpperCase(caracter) == lletra) {
								continuar = false;
								break; //rompemos el for
							}
						}
					} else { //si no es una letra
						continuar = false;
					}
				}
				
				if (!continuar) {
					break;
				}
			}
		//Si la matricula no tiene exactamente 7 digitos
		} else {
			continuar = false;
		}
		
		//Si no cumplia con los requisitos ADEU
		return continuar;
	}

}
