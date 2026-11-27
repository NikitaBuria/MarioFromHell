import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

// Remembers which movement keys are held down: A / D or the arrows to walk, Space / W / Up to jump.
public class KeyHandler extends KeyAdapter {

    private boolean leftPressed;
    private boolean rightPressed;
    private boolean jumpPressed;

    @Override
    public void keyPressed(KeyEvent e) {
        setKey(e.getKeyCode(), true);
    }

    @Override
    public void keyReleased(KeyEvent e) {
        setKey(e.getKeyCode(), false);
    }

    private void setKey(int keyCode, boolean pressed) {
        switch (keyCode) {
            case KeyEvent.VK_A, KeyEvent.VK_LEFT -> leftPressed = pressed;
            case KeyEvent.VK_D, KeyEvent.VK_RIGHT -> rightPressed = pressed;
            case KeyEvent.VK_SPACE, KeyEvent.VK_W, KeyEvent.VK_UP -> jumpPressed = pressed;
            default -> { }
        }
    }

    public boolean isLeftPressed() {
        return leftPressed;
    }

    public boolean isRightPressed() {
        return rightPressed;
    }

    public boolean isJumpPressed() {
        return jumpPressed;
    }
}
