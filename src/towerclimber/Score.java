package towerclimber;

import java.awt.*;

public class Score {
    private int score = 0;

    public void increment(int value) {
        score += value;
    }

    public void draw(Graphics g) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 18));
        g.drawString("Score: " + score, 10, 20);
    }

    public int getScore() {
        return score;
    }
}
