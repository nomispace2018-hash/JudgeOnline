package a12_06_firstAndLastLetter;

import java.util.Scanner;

public class FirstAndLastLetter {
    public static void main(String[] args ) {
       
        Scanner scanner = new Scanner(System.in);
       
        //Pedimos palabra
		System.out.println("Enter word:");
		String word = scanner.nextLine();
		
		//Variables
		int paraulesValides = 0;
		boolean valid = false;
		String paraulesOk = "";
				
		while (!word.equalsIgnoreCase("end")) {
			if (Character.isLetter(word.charAt(0)) && Character.isLetter(word.charAt(word.length() -1)) && word.length() >= 2) { //Si el primer digito y el ultimo son letras (A-Z)
				valid = true;
				
				if (Character.toLowerCase(word.charAt(0)) == Character.toLowerCase(word.charAt(word.length() - 1))) {
					paraulesValides++;
					paraulesOk += word + "\n";
				}
			}
			
			System.out.println("Enter word:");
			word = scanner.nextLine();
			
		}
		
		//Imprimir resultats
		if (!valid) {
			System.out.println("No words entered");
		} else {
			System.out.println("Total words: " + paraulesValides);
			System.out.println(paraulesOk);
		}
	}
}
