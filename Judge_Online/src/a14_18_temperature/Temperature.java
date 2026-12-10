package a14_18_temperature;
import java.util.Scanner;

public class Temperature {
	public static void main(String[] args) {
	    
	    Scanner scanner = new Scanner(System.in);
        
        //Pedimos temperatura
        System.out.println("Enter the temperature value:");
        float temperature = scanner.nextFloat();
        
        //Pedimos unidad de la fuente
        System.out.println("Enter the source unit (C, F, K, R):");
        char sourceUnit = scanner.next().toUpperCase().charAt(0);
        
        //Pedimos unidad del target
        System.out.println("Enter the target unit (C, F, K, R):");
        char targetUnit = scanner.next().toUpperCase().charAt(0);
        
        //creamos instancia
        Temperature convert = new Temperature();
        float resultat = 0;
        
        //imprimir resultados
        if (sourceUnit == targetUnit) {
            System.out.println("Source and target units cannot be the same!");
        } else {
            //C
            if (sourceUnit == 'C') {
                if (targetUnit == 'F') {
                    resultat = convert.cToF(temperature);
                } else if (targetUnit == 'K') {
                    resultat = convert.cToK(temperature);
                } else if (targetUnit == 'R') {
                    resultat = convert.cToR(temperature);
                }
            //F
            } else if (sourceUnit == 'F') {
                if (targetUnit == 'C') {
                    resultat = convert.fToC(temperature);
                } else if (targetUnit == 'K') {
                    resultat = convert.fToK(temperature);
                } else if (targetUnit == 'R') {
                    resultat = convert.fToR(temperature);
                }
            //K
            } else if (sourceUnit == 'K') {
                if (targetUnit == 'C') {
                    resultat = convert.kToC(temperature);
                } else if (targetUnit == 'F') {
                    resultat = convert.kToF(temperature);
                } else if (targetUnit == 'R') {
                    resultat = convert.kToR(temperature);
                }
            //R
            } else {
                if (targetUnit == 'C') {
                    resultat = convert.rToC(temperature);
                } else if (targetUnit == 'F') {
                    resultat = convert.rToF(temperature);
                } else if (targetUnit == 'K') {
                    resultat = convert.rToK(temperature);
                }
            }
        System.out.printf("%.2f%c is %.2f%c", temperature, sourceUnit, resultat, targetUnit);
        }
	}
	
	public float cToF(float c) {
	    return 32 + c * 9/5;
	}
    public float cToK(float c) {
        return c + 273.15f;
    }
    public float cToR(float c) {
        return (c + 273.15f) * 9/5;
    }
    public float fToC(float f) {
        return (f - 32) * 5/9;
    }
    public float fToK(float f) {
        return (f + 459.67f) * 5/9;
    }
    public float fToR(float f) {
        return f + 459.67f;
    }
    public float kToC(float k) {
        return k - 273.15f;
    }
    public float kToF(float k) {
        return k * 9/5 - 459.67f;
    }
    public float kToR(float k) {
        return k * 9/5;
    }
    public float rToC(float r) {
        return (r - 491.67f) * 5/9;
    }
    public float rToF(float r) {
        return r - 459.67f;
    }
    public float rToK(float r) {
        return r * 5 / 9;
    }
}