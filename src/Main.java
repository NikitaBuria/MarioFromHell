import javax.swing.JFrame;

public class Main {

    public static void main(String[] args) {
        JFrame window = new JFrame("Mario From Hell");
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setResizable(false);

        GameScene gameScene = new GameScene();
        window.add(gameScene);
        window.pack();
        window.setLocationRelativeTo(null);
        window.setVisible(true);

        gameScene.startGameLoop();
    }
}
