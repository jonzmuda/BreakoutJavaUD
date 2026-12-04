import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.Rectangle;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.swing.JPanel;
import javax.swing.Timer;


/**

Main handler of game logic
collision, scoring, lives, input, rendering, all managed
power ups, difficulity

@see Ball
@see Paddle
@see Brick
@see PowerUp
@version 1.0
 */

public class Game extends JPanel implements ActionListener, KeyListener {

    // ----- Screen / layout constants -----
    public static final int WIDTH = 600;
    public static final int HEIGHT = 650;
    /** Delay between game-loop ticks in milliseconds (~60 FPS). */
    private static final int TICK_MS = 16;

    // ----- Brick grid constants -----
    /** Number of brick rows. */
    private static final int ROWS = 5;
    /** Number of brick columns. */
    private static final int COLS = 10;
    /** Left/right margin before the first/last brick column. */
    private static final int GRID_MARGIN_X = 6;
    /** Top margin before the first brick row. */
    private static final int GRID_MARGIN_Y = 60;
    /** Horizontal gap between bricks. */
    private static final int GAP = 2;

    // ----- Game objects -----
    /** The player's paddle. */
    private Paddle paddle;
    /** The bouncing ball. */
    private Ball ball;
    /** The wall of bricks as a 2D array (null entries mean "no brick here"). */
    private Brick[][] bricks;
   /** The power-ups in the game. */
    private PowerUp[] PowerUps;
   
    // ----- Game state -----
    /** The main game-loop timer. */
    private Timer timer;
    /** Current score. */
    private int score;
    /** Remaining lives. */
    private int lives;
    /** True while the left arrow / A key is held. */
    private boolean leftHeld;
    /** True while the right arrow / D key is held. */
    private boolean rightHeld;
    /** True once the game has ended (win or loss). */
    private boolean gameOver;
    /** True if the player won (all bricks cleared). */
    private boolean won;
    /** Dev Tool force win, Commented Out for Submission
    private boolean forceWin = false; //cheat code to force win */

    private boolean started = false;
    private boolean paused = false;
    private int highScore;
    private int difficulty = 1;
    private int ballSpeed = 3;
    private int menuSelection = 0;
    private static final Path HIGH_SCORE_FILE = Path.of(System.getProperty("user.home"), ".breakout-high-score");

    /**
     * Builds the game panel, sets its size, registers keyboard input, and
     * initializes all game objects.
     */
    public Game() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        score = 0;
        highScore = loadHighScore();
        lives = 3;
        gameOver = false;
        won = false;

        paddle = new Paddle(WIDTH, HEIGHT);
        resetBall();
        createBricks();
    }

    /** Starts the game loop. Called once from {@link Breakout#main}. */
    public void start() {
        timer = new Timer(TICK_MS, this);
        timer.start();
    }

    /**
     * Places the ball just above the paddle with an initial upward velocity.
     * Called at the start and after a life is lost.
     */
    private void resetBall() {
        ball = new Ball(WIDTH / 2, HEIGHT - 70, ballSpeed, -ballSpeed);
    }

    /**
     * Fills the {@link #bricks} 2D array. Each row gets its own color and point
     * value, so higher rows are worth more (this also satisfies the
     * "different brick types" enhanced feature).
     */
    private void createBricks() {
        bricks = new Brick[ROWS][COLS];
        Color[] rowColors = { Color.RED, Color.ORANGE, Color.YELLOW,
                              Color.GREEN, Color.CYAN };
        int[] rowPoints = { 50, 40, 30, 20, 10 };

        int cellWidth = Brick.WIDTH + GAP;
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                int bx = GRID_MARGIN_X + c * cellWidth;
                int by = GRID_MARGIN_Y + r * (Brick.HEIGHT + GAP);
                /**Difficulty Levels: Added three difficulty settings that control how many hits bricks can take before breaking.
                 - Easy: All bricks break in 1 hit.
                 - Medium: Bottom 3 rows take 1 hit, top 2 rows take 2 hits.
                 - Hard: Bottom 3 rows take 2 hits, top 2 rows take 3 hits.
                 **/
                int hits = 1;

                if (difficulty == 1 && r < 2) {
                    hits = 2;
                }

                if (difficulty == 2) {
                    hits = 2;

                    if (r < 2) {
                        hits = 3;
                    }
                }
                bricks[r][c] = new Brick(bx, by, rowPoints[r], rowColors[r], hits);
            }
        }
    
    
    this.PowerUps = new PowerUp[5]; // initiates the array // fixed issue that was crashing the game
    }

    // ================================================================
    //  GAME LOOP
    // ================================================================

    /**
     * Called automatically by the timer on every tick. Advances the game one
     * step and requests a repaint. Do not modify this method.
     *
     * @param e the timer action event (unused)
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver && started && !paused) {
            update();
        }
        repaint();
    }

    /**
     * Runs one step of game logic: moves the paddle, moves the ball, handles
     * all collisions, and checks win/lose conditions.
     */
    private void update() {
        // Paddle movement based on held keys (already wired for you).
        if (leftHeld) {
            paddle.moveLeft();
        }
        if (rightHeld) {
            paddle.moveRight();
        }
        // Makes Power Ups fall down screen
        for (PowerUp powerUp : PowerUps) { // cycles through the array
            if (powerUp != null) { // if they exist
                powerUp.descent(); // calls descent to make them fall
            }
        }
        ball.update();
        checkWallCollisions();
        checkPaddleCollision();
        checkBrickCollisions();
        checkLoseCondition();
        checkWinCondition();
    }

    // ================================================================
    //  COLLISION LOGIC  (your TODOs)
    // ================================================================

    /**
     * Bounces the ball off the left, right, and top walls.
     *
     * TODO:
     *   - If the ball's x is at or past the left edge (x <= 0) OR at or past
     *     the right edge (x + Ball.SIZE >= WIDTH), call ball.bounceX().
     *   - If the ball's y is at or past the top edge (y <= 0),
     *     call ball.bounceY().
     *   (The BOTTOM wall is NOT handled here — falling past the bottom costs a
     *    life, which you handle in checkLoseCondition().)
     * Difficulty: Medium
     */



    private void checkWallCollisions() {
        // TODO: reverse ball direction when it hits a side or the top wall
        int x = ball.getX();
        int y = ball.getY();
        //12 is ball size, 600 is width
        if(x <= 0 || x+12 >= 600){
            ball.bounceX();
        }
        if(y <= 0){
            ball.bounceY();
        }    }

    /**
     * Bounces the ball upward when it strikes the paddle.
     *
     * TODO:
     *   - If ball.getBounds() intersects paddle.getBounds() AND the ball is
     *     moving downward (ball.getDy() > 0), call ball.bounceY().
     *   - (Optional polish) Adjust ball.setDx(...) based on where it hit the
     *     paddle so the player can aim.
     * Hint: Rectangle has an intersects(Rectangle) method.
     * Difficulty: Medium
     */
    private void checkPaddleCollision() {
        // TODO: bounce the ball off the paddle
        if(ball.getBounds().intersects(paddle.getBounds()) && ball.getDy() > 0){
            ball.bounceY();
        } 
    //Adds powerup collision
        for (int i = 0; i < PowerUps.length; i++) { // cycles array
            if (PowerUps[i] != null && PowerUps[i].getCollision().intersects(paddle.getBounds())){ // checks the powerup for collsion with paddle, line above from ball check as baseline
                Color color = PowerUps[i].getColor(); // color finder, the colors do different things
            if (color.equals(Color.GREEN)) { // GREEN 
               if (lives < 5) // Caps Lives at 5, as to not make the game too easy
                lives++; // Extra Life
            } 
            else if (color.equals(Color.BLUE)) { //Blue DOESNT WORK YET JUST DISAPPEARS
                // Bonus Ball
                // Spawns a new ball as if resetting, will be blue instead of white, and not subtract from lives if it goes off screen
            } 
            else if (color.equals(Color.RED)) { //RED DOESNT WORK YET JUST DISAPPEARS
                // Will make paddle wider for a short period of game time
            } 
            else if (color.equals(Color.YELLOW)) { // YELLOW DOESNT WORK YET JUST DISAPPEARS
                // Will drop ball speed for a short period of game time
            }
            PowerUps[i] = null; // Removes powerup from array after collection
         }
        }
    


     //If the powerups go off screen they despawn
     for (int i = 0; i < PowerUps.length; i++){
        if(PowerUps[i] != null){
            if(PowerUps[i].getUpy() > HEIGHT){
                PowerUps[i] = null;
            }
        }
    }
}

    /**
     * Checks the ball against every brick in the 2D array. The first live brick
     * the ball overlaps is destroyed; the ball bounces and the score increases.
     *
     * TODO:
     *   - Loop over every row r and column c of the bricks array.
     *   - Skip bricks that are null or already destroyed.
     *   - If ball.getBounds() intersects brick.getBounds():
     *         * mark the brick destroyed  (brick.setDestroyed(true))
     *         * add brick.getPoints() to score
     *         * call ball.bounceY()
     *         * return  (handle at most one brick per tick)
     * Difficulty: Hard
     */
    private void checkBrickCollisions() {
        // TODO: destroy the first brick the ball hits, score it, and bounce
        for(int i = 0; i < ROWS; ++i ){
            for(int j = 0; j < COLS; j++){
                Brick brick = bricks[i][j];

                if((brick != null) && (!brick.isDestroyed()) ){
                    if(ball.getBounds().intersects(brick.getBounds())) {
                        brick.hit();
                        playSound("hitHurt.wav");
                        // Award points once, when the brick is destroyed.
                        if (brick.isDestroyed()) {
                            score += brick.getPoints();
                            PowerUp spawned = null;

                            if (Math.random() < 0.40) {
                                spawned = brick.spawnPowerUp();
                            }// Spawn a power-up when the brick is destroyed
                            if (spawned != null) { // Check if a power-up was spawned
                                for (int k = 0; k < PowerUps.length; k++) { // cycles through array
                                    if (PowerUps[k] == null) { // Find the first empty slot
                                        PowerUps[k] = spawned; // Add the spawned power-up to the array
                                        break;
                                    }
                                }
                        }
                        }
                        if (ball.getDy() < 0) {
                            ball.setY(brick.getBounds().y + Brick.HEIGHT);
                        } else {
                            ball.setY(brick.getBounds().y - Ball.SIZE);
                        }
                        ball.bounceY();
                        return;
                    }
                }
            }
        }
    }

    // ================================================================
    //  WIN / LOSE LOGIC  (your TODOs)
    // ================================================================

    /**
     * Ends the game as a WIN when every brick has been destroyed.
     *
     * TODO:
     *   - Loop over the bricks array.
     *   - If any brick is non-null and NOT destroyed, there are bricks left,
     *     so return without ending the game.
     *   - If the loop finishes with no live bricks, set won = true and
     *     call endGame().
     * Difficulty: Easy
     */
    private void checkWinCondition() {
        // TODO: if no live bricks remain, win the game
      // if(!forceWin){ //Check For Dev Tool Force Win, Used to Test Win Condition, Commented Out for Submission
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                Brick brick = bricks[i][j];

                if ((brick != null) && (!brick.isDestroyed())) {
                    return;
                }
            }
        }
       //} // See above comment
    
    won = true;     //  Removed End Game, Creates new Bricks, Adds 300 points for clearing Screen, Increases Ball Speed up to max 8
       score += 300;
       if(ballSpeed < 8){
        ballSpeed++;
       }
       resetBall();
       createBricks();
       // forceWin = false; //Reset for Dev Tool Force Win, Used to Test Win Condition, Commented Out for Submission
    }

    
    /**
     * Handles the ball falling below the bottom of the screen: the player loses
     * a life. When no lives remain, the game ends as a LOSS.
     *
     * TODO:
     *   - If the ball's y has gone past the bottom (ball.getY() > HEIGHT):
     *         * subtract 1 from lives
     *         * if lives <= 0: set won = false and call endGame()
     *         * otherwise: call resetBall() to send a new ball from the paddle
     * Difficulty: Easy
     */
    private void checkLoseCondition() {
        // TODO: lose a life when the ball falls off the bottom; end at 0 lives
        if(ball.getY() > HEIGHT){
            lives--;
            playSound("explosion.wav");

            if(lives <= 0){
                won = false;
                endGame();
            } else {
                resetBall();
            }
        }
    }

    private void endGame() {
        gameOver = true;
        if (score > highScore) {
            highScore = score;
            saveHighScore();
        }
        if (timer != null) {
            timer.stop();
        }
    }

    private void playSound(String filename) {
        try {
            Clip clip = AudioSystem.getClip();
            Path soundPath = Path.of("Java", "sfx", filename);
            if (!Files.exists(soundPath)) soundPath = Path.of("sfx", filename);
            clip.open(AudioSystem.getAudioInputStream(soundPath.toFile()));
            clip.start();
        } catch (Exception ex) {
            System.err.println("Could not play sound " + filename + ": " + ex.getMessage());
        }
    }

    private int loadHighScore() {
        try {
            return Math.max(0, Integer.parseInt(Files.readString(HIGH_SCORE_FILE).trim()));
        } catch (IOException | NumberFormatException ex) {
            return 0;
        }
    }

    private void saveHighScore() {
        try {
            Files.writeString(HIGH_SCORE_FILE, Integer.toString(highScore));
        } catch (IOException ex) {
            System.err.println("Could not save high score: " + ex.getMessage());
        }
    }

    private void restartGame() {
        score = 0;
        lives = 3;
        gameOver = false;
        won = false;
        paused = false;
        started = true;
        leftHeld = false;
        rightHeld = false;
        paddle = new Paddle(WIDTH, HEIGHT);
        resetBall();
        createBricks();
        if (timer != null) timer.start();
        repaint();
    }

    // ================================================================
    //  RENDERING  (done for you)
    // ================================================================

    /**
     * Draws the entire scene: bricks, paddle, ball, HUD, and — when the game is
     * over — the win/lose screen.
     *
     * @param g the graphics context provided by Swing
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if(!started){
            //draw title, + press enter to start
            g.setColor(Color.WHITE);
            g.setFont(new Font("Monospaced", Font.BOLD, 18));
            g.drawString("High Score: " + highScore, 12, 30);
            g.drawString("Press Enter to Start", 12, 60);
            drawSettings(g, 100);
            return;
        }
        if(paused){
            //draw title, + press enter to start
            g.setColor(Color.WHITE);
            g.setFont(new Font("Monospaced", Font.BOLD, 18));
            g.drawString("High Score: " + highScore, 12, 30);
            g.drawString("Game Paused. Press P to Resume", 12, 60);
            g.drawString("Press R to Restart Game", 12, 85);
            drawSettings(g, 125);
            return;
        }


        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (bricks[r][c] != null) {
                    bricks[r][c].draw(g);
                }
            }
        }

        paddle.draw(g);
        ball.draw(g);
        drawHud(g);
     
        if (PowerUps != null) { // do they exist? // kept crashing before adding
        for(int i = 0; i < PowerUps.length; i++){ // Draw power-ups if they exist
            if(PowerUps[i] != null){ // this ones just for saftey
                PowerUps[i].draw(g); // calls draw from PowerUp.java basline was ball.java
         }
        }
    }

        if (gameOver) {
            drawGameOver(g);
        }
    }

    /**
     * Draws the score and remaining lives at the top of the screen.
     *
     * @param g the graphics context to draw on
     */
    private void drawHud(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Monospaced", Font.BOLD, 18));
        g.drawString("Score: " + score, 12, 25);
        g.drawString("Lives: " + lives, WIDTH - 110, 25);
    }

    private void drawSettings(Graphics g, int y) {
        g.drawString((menuSelection == 0 ? "> " : "  ") + "Difficulty: "
                + new String[] {"Easy", "Medium", "Hard"}[difficulty], 12, y);
        g.drawString((menuSelection == 1 ? "> " : "  ") + "Ball speed: " + ballSpeed, 12, y + 30);
        g.drawString("Up/Down: select   Left/Right: adjust", 12, y + 65);
    }

    /**
     * Draws the centered win or loss message with the final score.
     *
     * @param g the graphics context to draw on
     */
    private void drawGameOver(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("SansSerif", Font.BOLD, 40));
        String msg = won ? "YOU WIN!" : "GAME OVER";
        g.drawString(msg, WIDTH / 2 - 120, HEIGHT / 2 - 20);

        g.setFont(new Font("SansSerif", Font.PLAIN, 22));
        g.drawString("Final Score: " + score, WIDTH / 2 - 90, HEIGHT / 2 + 20);
        g.setFont(new Font("SansSerif", Font.PLAIN, 18));
        g.drawString("Press Enter to Play Again", WIDTH / 2 - 115, HEIGHT / 2 + 55);
    }

    // ================================================================
    //  KEYBOARD INPUT  (done for you)
    // ================================================================

    /**
     * Sets movement flags when a key is pressed.
     *
     * @param e the key event
     */
    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();
        if (!started || paused) {
            if (code == KeyEvent.VK_UP || code == KeyEvent.VK_DOWN) {
                menuSelection = 1 - menuSelection;
                repaint();
                return;
            }
            if (code == KeyEvent.VK_LEFT || code == KeyEvent.VK_RIGHT) {
                int change = code == KeyEvent.VK_RIGHT ? 1 : -1;
                if (menuSelection == 0) difficulty = Math.max(0, Math.min(2, difficulty + change));
                else ballSpeed = Math.max(2, Math.min(8, ballSpeed + change));
                if (ball != null && !started) resetBall();
                repaint();
                return;
            }
        }
        if (code == KeyEvent.VK_ENTER && gameOver) {
            restartGame();
            return;
        }
        if (code == KeyEvent.VK_R && started && !gameOver) {
            restartGame();
            return;
        }
        if (code == KeyEvent.VK_LEFT || code == KeyEvent.VK_A) {
            leftHeld = true;
        }
        if (code == KeyEvent.VK_RIGHT || code == KeyEvent.VK_D) {
            rightHeld = true;
        }
        if (code == KeyEvent.VK_ENTER) {
            //enter pressed, start game
            if (!started) playSound("blipSelect.wav");
            started = true;
        }

        if (code == KeyEvent.VK_P) {
            //pause key pressed, pause game
            paused = !paused;
        } 
    
        /* if (code == KeyEvent.VK_I) {
            //Dev Tool force win, Remove Before Submission, copied from above code, thx Jon
            forceWin = true; // sets the check that makes the game act like you finished the screen
        }
            */
    }
    
    

    /**
     * Clears movement flags when a key is released.
     *
     * @param e the key event
     */
    @Override
    public void keyReleased(KeyEvent e) {
        int code = e.getKeyCode();
        if (code == KeyEvent.VK_LEFT || code == KeyEvent.VK_A) {
            leftHeld = false;
        }
        if (code == KeyEvent.VK_RIGHT || code == KeyEvent.VK_D) {
            rightHeld = false;
        }
    }

    /**
     * Unused, but required by the KeyListener interface.
     *
     * @param e the key event
     */
    @Override
    public void keyTyped(KeyEvent e) {
        // Not used.
    }
}

