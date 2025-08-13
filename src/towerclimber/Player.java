package towerclimber;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.util.ArrayList;

public class Player {
    int x, y, width = 40, height = 40;
    int dy = 0;
    boolean left = false, right = false, jumping = false;
    int gravity = 1;
    int jumpStrength = -15;

    public Player(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void update() {
        if (left) x -= 5;
        if (right) x += 5;

        dy += gravity;
        y += dy;
    }

    public void draw(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillRect(x, y, width, height);
    }

    public void checkPlatformCollision(ArrayList<Platform> platforms) {
        for (Platform platform : platforms) {
            Rectangle playerRect = new Rectangle(x, y, width, height);
            if (playerRect.intersects(platform.getBounds()) && dy > 0) {
                y = platform.y - height;
                dy = jumpStrength;
            }
        }
    }

    public boolean isFallingOffScreen() {
        return y > 600;
    }

    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        if (key == KeyEvent.VK_LEFT) left = true;
        if (key == KeyEvent.VK_RIGHT) right = true;
        if (key == KeyEvent.VK_SPACE && !jumping) {
            dy = jumpStrength;
            jumping = true;
        }
    }

    public void keyReleased(KeyEvent e) {
        int key = e.getKeyCode();
        if (key == KeyEvent.VK_LEFT) left = false;
        if (key == KeyEvent.VK_RIGHT) right = false;
        if (key == KeyEvent.VK_SPACE) jumping = false;
    }
}
