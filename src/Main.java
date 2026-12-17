import java.util.NoSuchElementException;

public class Main {
    public static void main(String[] args) {
        try {
            Game game = new Game();
            game.start();
        } catch (NoSuchElementException endOfInput) {
            System.out.println("\nGame ended.");
        }
    }
}
