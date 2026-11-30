import java.util.Scanner;

public class RunGame {

    public static Scanner askUser = new Scanner(System.in);         //One shared scanner for the whole game so input isn't lost between classes
    public static void main(String[] args) {
        GameSetup game = new GameSetup();
        game.setupGame();
        game.startGame();

        }
    }   
