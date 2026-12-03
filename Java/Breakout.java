import javax.swing.JFrame;

/** Compile / Run
 javac -d Class Java/*.java
 java -cp Class Breakout

 Compile AND Run
 ./Java/Breakout
 */


/**
entry point for game to run.
 * @see Game
 * @version 1.0
* */
public class Breakout {

    /**
     * Builds the window, adds the game panel, and starts the game loop.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        JFrame window = new JFrame("Breakout - CPS 150 Final Project");
        Game game = new Game();

        window.add(game);
        window.pack();                                   // size window to the panel
        window.setResizable(false);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setLocationRelativeTo(null);              // center on screen
        window.setVisible(true);

        game.requestFocusInWindow();                     // so key input is received
        game.start();
    }
}
