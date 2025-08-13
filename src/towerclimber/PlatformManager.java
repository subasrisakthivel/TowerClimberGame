package towerclimber;

import java.awt.*;
import java.util.ArrayList;
import java.util.Random;

public class PlatformManager {
    public ArrayList<Platform> platforms;
    Random rand = new Random();

    public PlatformManager() {
        platforms = new ArrayList<>();
        platforms.add(new Platform(200, 350));
        for (int i = 0; i < 10; i++) {
            platforms.add(new Platform(rand.nextInt(320), i * 60));
        }
    }

    public void update(int dy) {
        for (Platform p : platforms) {
            p.y += dy;
        }

        if (platforms.get(0).y > 600) {
            platforms.remove(0);
            platforms.add(new Platform(rand.nextInt(320), -60));
        }
    }

    public void draw(Graphics g) {
        for (Platform p : platforms) {
            p.draw(g);
        }
    }
}

