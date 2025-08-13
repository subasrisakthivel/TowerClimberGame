package towerclimber;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GamePanel extends JPanel implements Runnable, KeyListener {

    private Thread thread;
    private boolean running;
    private Player player;
    private PlatformManager platformManager;
    private Score score;

    public GamePanel() {
        setFocusable(true);
        setBackground(Color.BLACK);
        addKeyListener(this);
        player = new Player(200, 300);
        platformManager = new PlatformManager();
        score = new Score();
        start();
    }

    public void start() {
        running = true;
        thread = new Thread(this);
        thread.start();
    }

    public void run() {
        while (running) {
            update();
            repaint();
            try {
                Thread.sleep(17); // ~60 FPS
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void update() {
        player.update();
        player.checkPlatformCollision(platformManager.platforms);

        if (player.y < 300) {
            int scroll = 5;
            player.y += scroll;
            platformManager.update(scroll);
            score.increment(scroll);
        }

        if (player.isFallingOffScreen()) {
            running = false;
            JOptionPane.showMessageDialog(this, "Game Over!\nScore: " + score.getScore());
            System.exit(0);
        }
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        platformManager.draw(g);
        player.draw(g);
        score.draw(g);
    }

    public void keyPressed(KeyEvent e) {
        player.keyPressed(e);
    }

    public void keyReleased(KeyEvent e) {
        player.keyReleased(e);
    }

    public void keyTyped(KeyEvent e) {}
}

