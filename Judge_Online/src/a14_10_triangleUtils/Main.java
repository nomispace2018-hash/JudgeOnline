package a14_10_triangleUtils;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int option;
        double a, b, c;

        do {
            //Mostramos opciones
            menu();

            //Pedimos opcion
            System.out.println("Option?");
            option = scanner.nextInt();

            //Pedimos los costados
            if (option >= 1 && option <= 4) {

                System.out.println("Enter side a:");
                a = scanner.nextDouble();

                System.out.println("Enter side b:");
                b = scanner.nextDouble();

                System.out.println("Enter side c:");
                c = scanner.nextDouble();

                //Hacemos calculos en funcion de las opciones
                if (option == 1) {
                    System.out.println("Type: " + TriangleUtils.typeOfTriangle(a, b, c));

                } else if (option == 2) {
                	System.out.println("Area: " + round(TriangleUtils.area(a, b, c), (byte) 4));

                } else if (option == 3) {
                	System.out.println("Perimeter: " + round(TriangleUtils.perimeter(a, b, c), (byte) 4));

                } else if (option == 4) {
                    
                	//Comprobamos si los lados forman un triangulo
                    if (TriangleUtils.isTriangle(a, b, c)) {
                        System.out.printf("Angle A = %.4f%n", round(TriangleUtils.angleA(a, b, c), (byte) 4));
                        System.out.printf("Angle B = %.4f%n", round(TriangleUtils.angleB(a, b, c), (byte) 4));
                        System.out.printf("Angle C = %.4f%n", round(TriangleUtils.angleC(a, b, c), (byte) 4));

                    } else {
                        System.out.println("Type: " + TriangleUtils.ERROR);
                    }
                }
            }

        } while (option != 0);
    }

    //Mostramos el menu
    public static void menu() {
        System.out.println("1. Type of triangle");
        System.out.println("2. Area");
        System.out.println("3. Perimeter");
        System.out.println("4. The three angles");
        System.out.println("0. Exit");
    }

    //Redondeamos el resultado a los decimales indicados
    public static double round(double num, byte dec) {
        double multiplier = Math.pow(10, dec);

        return Math.round(num * multiplier) / multiplier;
    }
}
