package a14_33_slotMachine;
import java.util.Locale;
import java.util.Scanner;

public class SlotMachine {
    //variables i constants públiques
    public static Scanner scanner = new Scanner(System.in).useLocale(Locale.UK);
    public static final int BET = 10;
    public static int moneyMachine = 1000;
    public static int moneyPlayer = 100;

    public static void main(String[] args) {
        boolean end = false;

        //comprovem si tenim diners i si la maquina pot pagar el premi maxim (BET * 11 = 110)
        while (!end && moneyPlayer >= BET && moneyMachine >= BET * 11) {
            byte option = menu();

            if (option == 1) {
                //generem 3 figures randoms
                byte fruit1 = randomFruit();
                byte fruit2 = randomFruit();
                byte fruit3 = randomFruit();

                //mostrem les figures
                System.out.println("Result: " + figure(fruit1) + " " + figure(fruit2) + " " + figure(fruit3));

                //executem la jugada
                play(fruit1, fruit2, fruit3);
            } else {
                System.out.println("BYE!");
                end = true;
            }
        }
    }

    public static byte menu() {
        System.out.println("MENU: 1. Insert Coin / 0. Quit. Choose option:");
        byte option = scanner.nextByte();

        //validem que sigui 0 o 1
        while (option != 0 && option != 1) {
            System.out.println("MENU: 1. Insert Coin / 0. Quit. Choose option:");
            option = scanner.nextByte();
        }
        return option;
    }

    public static byte randomFruit() {
        //generem num aleatori entre 1 i 11
        int rand = (int) (Math.random() * 11 + 1);

        //agrupem per parelles del 1 al 5 pq tinguin el doble de probabilitat
        if (rand == 1 || rand == 2) {
            return 1;
        } else if (rand == 3 || rand == 4) {
            return 2;
        } else if (rand == 5 || rand == 6) {
            return 3;
        } else if (rand == 7 || rand == 8) {
            return 4;
        } else if (rand == 9 || rand == 10) {
            return 5;
        } else {
            return 6; //nomes surt si rand es igual a11 (meitat de probabilitat)
        }
    }

    public static String figure(byte val) {
        if (val == 1) {
            return "STRAWBERRY";
        } else if (val == 2) {
            return "BANANA";
        } else if (val == 3) {
            return "APPLE";
        } else if (val == 4) {
            return "LEMON";
        } else if (val == 5) {
            return "WATERMELON";
        } else if (val == 6) {
            return "STAR";
        } else {
            return "";
        }
    }

    public static boolean isTwoFruits(byte fruit1, byte fruit2, byte fruit3) {
        //2 fruites iguals (no estrelles) i la tercera diferent i no estrella
        if (fruit1 == fruit2 && fruit1 != 6 && fruit3 != fruit1 && fruit3 != 6) {
            return true;
        } else if (fruit1 == fruit3 && fruit1 != 6 && fruit2 != fruit1 && fruit2 != 6) {
            return true;
        } else if (fruit2 == fruit3 && fruit2 != 6 && fruit1 != fruit2 && fruit1 != 6) {
            return true;
        } else {
            return false;
        }
    }

    public static boolean isTwoFruitsOneStar(byte fruit1, byte fruit2, byte fruit3) {
        //2 fruites iguals (no estrelles) i l'altra és estrella (6)
        if (fruit1 == fruit2 && fruit1 != 6 && fruit3 == 6) {
            return true;
        } else if (fruit1 == fruit3 && fruit1 != 6 && fruit2 == 6) {
            return true;
        } else if (fruit2 == fruit3 && fruit2 != 6 && fruit1 == 6) {
            return true;
        } else {
            return false;
        }
    }

    public static boolean isThreeFruits(byte fruit1, byte fruit2, byte fruit3) {
        //3 fruites iguals i que no siguin estrelles
        if (fruit1 == fruit2 && fruit2 == fruit3 && fruit1 != 6) {
            return true;
        } else {
            return false;
        }
    }

    public static boolean isTwoStars(byte fruit1, byte fruit2, byte fruit3) {
        //exactament 2 estrelles
        if (fruit1 == 6 && fruit2 == 6 && fruit3 != 6) {
            return true;
        } else if (fruit1 == 6 && fruit3 == 6 && fruit2 != 6) {
            return true;
        } else if (fruit2 == 6 && fruit3 == 6 && fruit1 != 6) {
            return true;
        } else {
            return false;
        }
    }

    public static boolean isThreeStars(byte fruit1, byte fruit2, byte fruit3) {
        //les 3 figures són estrelles
        if (fruit1 == 6 && fruit2 == 6 && fruit3 == 6) {
            return true;
        } else {
            return false;
        }
    }

    public static String result(byte fruit1, byte fruit2, byte fruit3) {
        //comprovem per ordre de prioritat
        if (isThreeStars(fruit1, fruit2, fruit3)) {
            return "THREE STARS";
        } else if (isThreeFruits(fruit1, fruit2, fruit3)) {
            return "THREE FRUITS";
        } else if (isTwoStars(fruit1, fruit2, fruit3)) {
            return "TWO STARS";
        } else if (isTwoFruitsOneStar(fruit1, fruit2, fruit3)) {
            return "TWO FRUITS ONE STAR";
        } else if (isTwoFruits(fruit1, fruit2, fruit3)) {
            return "TWO FRUITS";
        } else {
            return "NOTHING";
        }
    }

    public static int prize(String result) {
        if (result.equals("TWO FRUITS")) {
            return BET;
        } else if (result.equals("TWO FRUITS ONE STAR")) {
            return BET * 3;
        } else if (result.equals("TWO STARS")) {
            return BET * 4;
        } else if (result.equals("THREE FRUITS")) {
            return BET * 5;
        } else if (result.equals("THREE STARS")) {
            return BET * 11;
        } else {
            return 0;
        }
    }

    public static void play(byte fruit1, byte fruit2, byte fruit3) {
        //comprovem resultat i premi
        String res = result(fruit1, fruit2, fruit3);
        int win = prize(res);

        //actualitzem els diners (es resta l'aposta i se suma el premi)
        moneyPlayer = moneyPlayer - BET + win;
        moneyMachine = moneyMachine + BET - win;

        //mostrem resultat i diners actualitzats
        System.out.println(res + " -> " + win);
        System.out.println("Money user: " + moneyPlayer);
        System.out.println("Money machine: " + moneyMachine);
    }
}