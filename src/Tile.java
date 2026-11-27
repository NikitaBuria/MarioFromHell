import java.awt.image.BufferedImage;

// One kind of map tile: its picture and whether the player collides with it.
public class Tile {

    public final BufferedImage image;
    public final boolean solid;

    public Tile(BufferedImage image, boolean solid) {
        this.image = image;
        this.solid = solid;
    }
}
