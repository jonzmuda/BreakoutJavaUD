import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;

/**
 *  Power-Ups in game, they fall from broken bricks with a random chance, as described in spawnPowerUp, they can be collected by the player using the paddle, if they reach the bottom of the screen
they are removed
Current Power-Ups: Extra Life, Bonus Ball, Expand Paddle, Slow Speed        
Type Will be tied to color of powerup  Green, Blue, Red, Yellow Respectively
Much of this is modeled afther Ball.Java
 * @author aLivingston
 * @see Game
 * @see Brick
 * @see Paddle
 * @version 1.0
*/
public class PowerUp {
    /** Diameter of the power-up in pixels. */
    public static final int DIAMETER = 20;

    /** Horizontal position of the power-up in pixels. */
    private int Upx;
    /** Vertical position of the power-up in pixels. */
    private int Upy;
    /** Vertical velocity in pixels per step (negative = up). */
    private int Updy;
    /** Color of the power-up. */
    private Color color;

    //PowerUp constructor using positions from bricks and a downward velocity
    public PowerUp(int Upx, int Upy, int Updy, Color color) {
        this.Upx = Upx;
        this.Upy = Upy;
        this.Updy = Updy;
        this.color = color;
    }
   //Makes ball fall down screen
    public void descent() {
        this.Upy += Updy;
    }
    //Collision detector for collecting power-ups
    public Rectangle getCollision() {
        return new Rectangle(Upx, Upy, DIAMETER, DIAMETER);
    }
    // Draws the power-up on the screen
    public void draw(Graphics g) {
        g.setColor(color);
        g.fillOval(Upx, Upy, DIAMETER, DIAMETER);
    }
    // Gets Color of powerup for determining type
    
    public Color getColor() {
        return color;
    }
    public int getUpy() {
        return Upy;
    }
    




}
