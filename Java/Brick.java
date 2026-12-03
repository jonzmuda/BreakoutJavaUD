import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;

/**
 * A single destructible brick. The wall of bricks is stored as a 2D array in
 * {@link Game}, exactly like the alien grid in Space Invaders.
 *
 * <p>Each brick has a point value and a color. A brick can be marked as
 * destroyed; destroyed bricks are skipped during drawing and collision
 * checks.</p>
 *
 * Key Concepts Used: classes/objects, variables.
 *  @see Game
 *  @see Ball
 *  @see PowerUp
 *  @version 1.0
 */
public class Brick {

    public static final int WIDTH = 57;
    public static final int HEIGHT = 20;

    private final int x;
    private final int y;

    //Points for destroyed brick
    private final int points;

    private final Color color;
    private boolean destroyed;

    private int hitsRemaining;

    /**
     * Creates a brick at the given position with a point value and color.
     *
     * @param x      top-left x position
     * @param y      top-left y position
     * @param points points awarded when destroyed
     * @param color  color used to draw the brick
     */
    public Brick(int x, int y, int points, Color color, int hitsRemaining) {
        this.x = x;
        this.y = y;
        this.points = points;
        this.color = color;
        this.destroyed = false;
        this.hitsRemaining = Math.max(1, hitsRemaining);
    }

    /**
     * Returns the brick's collision bounds for overlap testing.
     *
     * @return a rectangle matching the brick's position and size
     */
    public Rectangle getBounds() {
        return new Rectangle(x, y, WIDTH, HEIGHT);
    }

    /**
     * Draws the brick if it has not been destroyed.
     *
     * @param g the graphics context to draw on
     */
    public void draw(Graphics g) {
        if (destroyed) {
            return;
        }
        g.setColor(color);
        g.fillRect(x, y, WIDTH, HEIGHT);
        g.setColor(Color.BLACK);
        g.drawRect(x, y, WIDTH, HEIGHT);
    }

    /** @return true if this brick has been destroyed */
    public boolean isDestroyed() {
        return destroyed;
    }



    public int getHitsRemaining(){return hitsRemaining;}

    /** @param destroyed the new destroyed state */
    public void setDestroyed(boolean destroyed) { this.destroyed = destroyed; }

    /** @return the point value of this brick */
    public int getPoints() { return points; }

    public void hit() {
        if (destroyed) {
            return;
        }

        hitsRemaining--;
        if (hitsRemaining <= 0) {
            hitsRemaining = 0;
            destroyed = true;
        }
    }

      public PowerUp spawnPowerUp() { 
        if(destroyed == true){ // Is brick broken 
            if(Math.random() < 1.0){ // Chance to spawn powerup, Currently 100%
               Color[] powerUpColors = {Color.GREEN, Color.BLUE, Color.RED, Color.YELLOW}; // List of Colors
              Color colorChoice = powerUpColors[(int)(Math.random() * powerUpColors.length)]; // Randomly chooses Color
                return new PowerUp(x + WIDTH / 2 - PowerUp.DIAMETER / 2, y + HEIGHT, 2, colorChoice); // Makes new PowerUp // line 106 of Game.Java as baseline
            }
            
            }
        
        return null; // No powerup spawned
      }
    }
    

   