import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

// The game window's panel: owns the game loop, the camera and every system.
public class GameScene extends JPanel implements Runnable {

    // Screen settings: 24x24 pixel-art tiles drawn 3x larger.
    public static final int ORIGINAL_TILE_SIZE = 24;
    public static final int SCALE = 3;
    public static final int TILE_SIZE = ORIGINAL_TILE_SIZE * SCALE; // 72 px
    public static final int SCREEN_COLUMNS = 20;
    public static final int SCREEN_ROWS = 12;
    public static final int SCREEN_WIDTH = TILE_SIZE * SCREEN_COLUMNS; // 1440 px
    public static final int SCREEN_HEIGHT = TILE_SIZE * SCREEN_ROWS;   // 864 px

    private static final int FPS = 60;
    private static final long NANOS_PER_SECOND = 1_000_000_000L;

    private final BufferedImage sky = Assets.loadImage("/SkyBackground/sky1.png");

    final KeyHandler keyHandler = new KeyHandler();
    final TileManager tileManager = new TileManager("/Maps/tileLayOut.txt");
    final CollisionChecker collisionChecker = new CollisionChecker(tileManager);
    final Player player = new Player(this, keyHandler);

    // Top-left corner of the visible part of the world, in world pixels.
    int cameraX;
    int cameraY;

    private Thread gameThread;

    public GameScene() {
        setPreferredSize(new Dimension(SCREEN_WIDTH, SCREEN_HEIGHT));
        setBackground(Color.BLACK);
        setDoubleBuffered(true);
        addKeyListener(keyHandler);
        setFocusable(true);
    }

    public void startGameLoop() {
        gameThread = new Thread(this, "game-loop");
        gameThread.start();
        requestFocusInWindow();
    }

    // Fixed-timestep loop: update and repaint FPS times per second.
    @Override
    public void run() {
        double frameInterval = (double) NANOS_PER_SECOND / FPS;
        double delta = 0;
        long lastTime = System.nanoTime();

        while (gameThread != null) {
            long now = System.nanoTime();
            delta += (now - lastTime) / frameInterval;
            lastTime = now;

            if (delta >= 1) {
                update();
                repaint();
                delta--;
            } else {
                sleepBriefly();
            }
        }
    }

    private void sleepBriefly() {
        try {
            Thread.sleep(1);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private void update() {
        player.update();
        updateCamera();
    }

    // Keeps the player centred, but never shows anything outside the world.
    private void updateCamera() {
        int maxX = tileManager.getWorldWidth() - SCREEN_WIDTH;
        int maxY = tileManager.getWorldHeight() - SCREEN_HEIGHT;
        cameraX = clamp(player.x + player.width / 2 - SCREEN_WIDTH / 2, 0, Math.max(0, maxX));
        cameraY = clamp(player.y + player.height / 2 - SCREEN_HEIGHT / 2, 0, Math.max(0, maxY));
    }

    private static int clamp(int value, int min, int max) {
        return Math.max(min, Math.min(max, value));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.drawImage(sky, 0, 0, SCREEN_WIDTH, SCREEN_HEIGHT, null);
        tileManager.draw(g2, cameraX, cameraY);
        player.draw(g2, cameraX, cameraY);
    }
}
