import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

// Loads images from the classpath (the src folder), failing loudly if one is missing.
public final class Assets {

    private Assets() {
    }

    public static BufferedImage loadImage(String path) {
        try (InputStream stream = Assets.class.getResourceAsStream(path)) {
            if (stream == null) {
                throw new IllegalStateException("Missing image: " + path);
            }
            return ImageIO.read(stream);
        } catch (IOException e) {
            throw new IllegalStateException("Could not read image: " + path, e);
        }
    }
}
