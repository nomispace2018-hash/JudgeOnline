package a14_17_timeConverter;

import java.util.Scanner;

public class TimeConverter {

    // Constants
    public static final long HOURS_PER_DAY = 24;
    public static final long MINUTES_PER_HOUR = 60;
    public static final long SECONDS_PER_MINUTE = 60;

    // Inici
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Pedimos dias
        System.out.println("Enter number of days:");
        int days = scanner.nextInt();

        // Pedimos horas
        System.out.println("Enter the number of hours:");
        int hours = scanner.nextInt();

        // Pedimos minutos
        System.out.println("Enter the number of minutes:");
        int minutes = scanner.nextInt();

        // Pedimos segundos
        System.out.println("Enter the number in seconds:");
        int seconds = scanner.nextInt();

        // Creamos instancia
        TimeConverter time = new TimeConverter();

        // Mostramos resultados
        System.out.println("dToS: " + time.dToS(days) + " seconds");
        System.out.println("hToS: " + time.hToS(hours) + " seconds");
        System.out.println("mToS: " + time.mToS(minutes) + " seconds");
        System.out.println("msToS: " + time.msToS(minutes, seconds) + " seconds");
        System.out.println("hmsToS: " + time.hmsToS(hours, minutes, seconds) + " seconds");
        System.out.println("dhmsToS: " + time.dhmsToS(days, hours, minutes, seconds) + " seconds");
    }

    // Metodos
    public long dToS(int days) {
        return days * HOURS_PER_DAY * MINUTES_PER_HOUR * SECONDS_PER_MINUTE;
    }

    public long hToS(int hours) {
        return hours * MINUTES_PER_HOUR * SECONDS_PER_MINUTE;
    }

    public long mToS(int minutes) {
        return minutes * SECONDS_PER_MINUTE;
    }

    public long msToS(int minutes, int seconds) {
        return mToS(minutes) + seconds;
    }

    public long hmsToS(int hours, int minutes, int seconds) {
        return hToS(hours) + msToS(minutes, seconds);
    }

    public long dhmsToS(int days, int hours, int minutes, int seconds) {
        return dToS(days) + hmsToS(hours, minutes, seconds);
    }

}