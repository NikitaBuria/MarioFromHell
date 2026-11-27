// Anything that moves through the world: a position, a size and a velocity, all in pixels.
public abstract class Entity {

    public int x;
    public int y;
    public int width;
    public int height;

    public double velocityX;
    public double velocityY;
    public boolean onGround;
}
