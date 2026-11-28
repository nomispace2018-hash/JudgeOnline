package a14_10_triangleUtils;

public class TriangleUtils {

    //Definimos las constantes
    public static final String SCALENE = "Scalene";
    public static final String ISOSCELES = "Isosceles";
    public static final String EQUILATERAL = "Equilateral";
    public static final String ERROR = "Error";

    //Comprobamos si los lados forman un triangulo
    public static boolean isTriangle(double a, double b, double c) {

        return a + b > c && a + c > b && b + c > a;
    }

    //Devolvemos el tipo de triangulo
    public static String typeOfTriangle(double a, double b, double c) {

        if (!isTriangle(a, b, c)) {
            return ERROR;
        }

        if (a == b && b == c) {
            return EQUILATERAL;

        } else if (a == b || a == c || b == c) {
            return ISOSCELES;

        } else {
            return SCALENE;
        }
    }

    //Calculamos el area del triangulo
    public static double area(double a, double b, double c) {

        String type = typeOfTriangle(a, b, c);

        //Comprobamos si es un triangulo valido
        if (type.equals(ERROR)) {
            return -1;
        }

        //Formula del triangulo equilatero
        if (type.equals(EQUILATERAL)) {
            return (Math.sqrt(3) / 4) * a * a;
        }

        //Formula del triangulo isosceles
        if (type.equals(ISOSCELES)) {

            double equalSide;
            double differentSide;

            //Identificamos los lados iguales
            if (a == b) {
                equalSide = a;
                differentSide = c;

            } else if (a == c) {
                equalSide = a;
                differentSide = b;

            } else {
                equalSide = b;
                differentSide = a;
            }

            return (differentSide * Math.sqrt(
                    equalSide * equalSide -
                    (differentSide * differentSide) / 4
            )) / 2;
        }

        //Formula para el triangulo escaleno
        double p = perimeter(a, b, c) / 2;

        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }

    //Calculamos el perimetro
    public static double perimeter(double a, double b, double c) {

        return a + b + c;
    }

    //Calculamos el angulo A
    public static double angleA(double a, double b, double c) {

        return Math.toDegrees(Math.acos(
                (b * b + c * c - a * a) / (2 * b * c)
        ));
    }

    //Calculamos el angulo B
    public static double angleB(double a, double b, double c) {

        return Math.toDegrees(Math.acos(
                (a * a + c * c - b * b) / (2 * a * c)
        ));
    }

    //Calculamos el angulo C
    public static double angleC(double a, double b, double c) {

        return Math.toDegrees(Math.acos(
                (a * a + b * b - c * c) / (2 * a * b)
        ));
    }
}