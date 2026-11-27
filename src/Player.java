import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

// The player: walks with A/D, jumps with Space, falls with gravity and respawns after falling off the map.
public class Player extends Entity {

    private static final int TILE_SIZE = GameScene.TILE_SIZE;

    // Movement tuning, in pixels per frame (the game runs at 60 frames per second).
    private static final double WALK_SPEED = 5;
    private static final double JUMP_VELOCITY = -16;
    private static final double GRAVITY = 0.8;
    private static final double MAX_FALL_SPEED = 16; // stays below TILE_SIZE so the player never skips a tile

    private static final int FRAMES_PER_ANIMATION_STEP = 10;
    private static final int SPAWN_COLUMN = 3;
    private static final int SPAWN_ROW = 9;

    private final GameScene gameScene;
    private final KeyHandler keys;

    private final BufferedImage[] walkRight = {
            Assets.loadImage("/PlayerMovement/JohhnyMovesRight-1.png"),
            Assets.loadImage("/PlayerMovement/JohhnyMovesRight-2.png")
    };
    private final BufferedImage[] walkLeft = {
            Assets.loadImage("/PlayerMovement/JohhnyMovesLeft-1.png"),
            Assets.loadImage("/PlayerMovement/JohhnyMovesLeft-2.png")
    };
    private final BufferedImage jumpLeft = Assets.loadImage("/PlayerMovement/Jump-1.png");
    private final BufferedImage jumpRight = Assets.loadImage("/PlayerMovement/Jump-2.png");

    private boolean facingRight = true;
    private int animationFrame;
    private int animationCounter;

    public Player(GameScene gameScene, KeyHandler keys) {
        this.gameScene = gameScene;
        this.keys = keys;
        // The hitbox is a bit narrower than the 72x72 sprite so the player fits through gaps.
        width = TILE_SIZE - 24;
        height = TILE_SIZE - 8;
        respawn();
    }

    private void respawn() {
        x = SPAWN_COLUMN * TILE_SIZE;
        y = SPAWN_ROW * TILE_SIZE;
        velocityX = 0;
        velocityY = 0;
    }

    public void update() {
        handleInput();
        velocityY = Math.min(velocityY + GRAVITY, MAX_FALL_SPEED);
        gameScene.collisionChecker.move(this);

        if (y > gameScene.tileManager.getWorldHeight()) {
            respawn();
        }
        updateAnimation();
    }

    private void handleInput() {
        velocityX = 0;
        if (keys.isLeftPressed()) {
            velocityX -= WALK_SPEED;
            facingRight = false;
        }
        if (keys.isRightPressed()) {
            velocityX += WALK_SPEED;
            facingRight = true;
        }
        if (keys.isJumpPressed() && onGround) {
            velocityY = JUMP_VELOCITY;
        }
    }

    private void updateAnimation() {
        if (velocityX == 0) {
            animationFrame = 0;
            animationCounter = 0;
            return;
        }
        animationCounter++;
        if (animationCounter >= FRAMES_PER_ANIMATION_STEP) {
            animationFrame = (animationFrame + 1) % walkRight.length;
            animationCounter = 0;
        }
    }

    public void draw(Graphics2D g2, int cameraX, int cameraY) {
        BufferedImage image;
        if (!onGround) {
            image = facingRight ? jumpRight : jumpLeft;
        } else {
            image = facingRight ? walkRight[animationFrame] : walkLeft[animationFrame];
        }

        // Centre the sprite on the hitbox, feet on the ground.
        int screenX = x - cameraX - (TILE_SIZE - width) / 2;
        int screenY = y - cameraY - (TILE_SIZE - height);
        g2.drawImage(image, screenX, screenY, TILE_SIZE, TILE_SIZE, null);
    }
}
