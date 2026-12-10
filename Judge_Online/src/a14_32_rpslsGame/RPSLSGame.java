package a14_32_rpslsGame;
import java.util.Scanner;

public class RPSLSGame {
    //variables públicas
    public static Scanner scanner = new Scanner(System.in);
    public static int pointsPlayer = 0;
    public static int pointsComputer = 0;

    public static void main(String[] args) {
        //creem la instancia
        RPSLSGame game = new RPSLSGame();
        boolean end = false;

        while (!end) {
            //generem opció i juguem
            byte rand = game.randomRPSLS();
            game.play(rand);

            //preguntem si quiere volver a jugar
            if (!game.menuPlayAgain()) {
                end = true;
            }
        }
    }

    public String init() {
        return "**********************************************************************\n"
             + "* ROCK PAPER SCISSORS LIZARD SPOCK                    © Mia Vázquez  *\n"
             + "*                                                                    *\n"
             + "* An extension of the children's game of rock paper scissors,        *\n"
             + "* with two additional handshapes: lizard and Spock.                  *\n"
             + "* Rules:                                                             *\n"
             + "* Scissors cuts paper                                                *\n"
             + "* Paper covers rock                                                  *\n"
             + "* Rock crushes lizard                                                *\n"
             + "* Lizard poisons Spock                                               *\n"
             + "* Spock smashes scissors                                             *\n"
             + "* Scissors decapitates lizard                                        *\n"
             + "* Lizard eats paper                                                  *\n"
             + "* Paper disproves Spock                                             *\n"
             + "* Spock vaporizes rock                                               *\n"
             + "* and as it always has, rock crushes scissors.                        *\n"
             + "**********************************************************************";
    }

    public byte menuOption() {
        System.out.println("1:ROCK 2:PAPER 3:SCISSORS 4:LIZARD 5:SPOCK");
        System.out.println("CHOOSE YOUR OPTION:");
        byte option = scanner.nextByte();

        //validamos que estigui entre 1 i 5
        while (option < 1 || option > 5) {
            System.out.println("ERROR. CHOOSE YOUR OPTION:");
            option = scanner.nextByte();
        }
        return option;
    }

    public byte randomRPSLS() {
        //num aleatori entre 1 i 5
        return (byte) (Math.random() * 5 + 1);
    }

    public String getText(byte val) {
        if (val == 1) {
            return "ROCK";
        } else if (val == 2) {
            return "PAPER";
        } else if (val == 3) {
            return "SCISSORS";
        } else if (val == 4) {
            return "LIZARD";
        } else if (val == 5) {
            return "SPOCK";
        } else {
            return "";
        }
    }

    public String winner(byte player, byte computer) {
        //comprobamos valores fuera de rango
        if (player <= 0 || player >= 6 || computer <= 0 || computer >= 6) {
            return "error";
        }

        //empate
        if (player == computer) {
            return "draw";
        }

        //casos en los que gana el jugador
        if (player == 1 && (computer == 3 || computer == 4)) {
            return "player";
        } else if (player == 2 && (computer == 1 || computer == 5)) {
            return "player";
        } else if (player == 3 && (computer == 2 || computer == 4)) {
            return "player";
        } else if (player == 4 && (computer == 2 || computer == 5)) {
            return "player";
        } else if (player == 5 && (computer == 1 || computer == 3)) {
            return "player";
        } else {
            return "computer";
        }
    }

    public boolean menuPlayAgain() {
        System.out.println("DO YOU WANT TO PLAY AGAIN? (1.YES, 2.NO):");
        byte option = scanner.nextByte();

        while (option != 1 && option != 2) {
            System.out.println("ERROR. DO YOU WANT TO PLAY AGAIN? (1.YES, 2.NO):");
            option = scanner.nextByte();
        }

        if (option == 1) {
            return true;
        } else {
            return false;
        }
    }

    public void play(int rand) {
        //pedimos la opcion al jugador y convertimos rand a byte
        byte player = menuOption();
        byte computer = (byte) rand;

        //mostramos eleccions
        System.out.println("Player: " + getText(player));
        System.out.println("Computer: " + getText(computer));

        //comprovem el guanyador
        String win = winner(player, computer);
        System.out.println("The winner is : " + win);

        //actualitzem els punts
        if (win.equals("player")) {
            pointsPlayer++;
        } else if (win.equals("computer")) {
            pointsComputer++;
        }

        //mostrem el marcadoer
        System.out.println("Points player: " + pointsPlayer);
        System.out.println("Points Computer: " + pointsComputer);
    }
}