import java.awt.Graphics2D;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

// Loads the level from a text file (one digit per tile) and draws the visible part of it.
public class TileManager {

    private static final int TILE_SIZE = GameScene.TILE_SIZE;

    // The digit in the map file is the index into this array.
    private final Tile[] tiles = {
            new Tile(Assets.loadImage("/Tiles/ground1.png"), true),       // 0: rock ground
            new Tile(Assets.loadImage("/Tiles/ground2.png"), true),       // 1: brown platform
            new Tile(Assets.loadImage("/Tiles/ground6.png"), true),       // 2: deep rock
            new Tile(null, false)                                          // 3: empty air (the sky background shows through)
    };

    private final int[][] map; // map[row][column]

    public TileManager(String mapPath) {
        map = loadMap(mapPath);
    }

    private static int[][] loadMap(String path) {
        InputStream stream = TileManager.class.getResourceAsStream(path);
        if (stream == null) {
            throw new IllegalStateException("Missing map: " + path);
        }

        List<int[]> rows = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(stream))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }
                int[] row = new int[line.length()];
                for (int column = 0; column < line.length(); column++) {
                    row[column] = Character.digit(line.charAt(column), 10);
                }
                rows.add(row);
            }
        } catch (IOException e) {
            throw new IllegalStateException("Could not read map: " + path, e);
        }
        return rows.toArray(new int[0][]);
    }

    public int getRows() {
        return map.length;
    }

    public int getColumns() {
        return map[0].length;
    }

    public int getWorldWidth() {
        return getColumns() * TILE_SIZE;
    }

    public int getWorldHeight() {
        return getRows() * TILE_SIZE;
    }

    // The left and right edges of the world act as walls; above and below the map is open air.
    public boolean isSolid(int column, int row) {
        if (column < 0 || column >= getColumns()) {
            return true;
        }
        if (row < 0 || row >= getRows()) {
            return false;
        }
        return tiles[map[row][column]].solid;
    }

    // Draws only the tiles the camera can see.
    public void draw(Graphics2D g2, int cameraX, int cameraY) {
        int firstColumn = Math.max(0, cameraX / TILE_SIZE);
        int lastColumn = Math.min(getColumns() - 1, (cameraX + GameScene.SCREEN_WIDTH) / TILE_SIZE);
        int firstRow = Math.max(0, cameraY / TILE_SIZE);
        int lastRow = Math.min(getRows() - 1, (cameraY + GameScene.SCREEN_HEIGHT) / TILE_SIZE);

        for (int row = firstRow; row <= lastRow; row++) {
            for (int column = firstColumn; column <= lastColumn; column++) {
                Tile tile = tiles[map[row][column]];
                if (tile.image == null) {
                    continue;
                }
                int screenX = column * TILE_SIZE - cameraX;
                int screenY = row * TILE_SIZE - cameraY;
                g2.drawImage(tile.image, screenX, screenY, TILE_SIZE, TILE_SIZE, null);
            }
        }
    }
}
