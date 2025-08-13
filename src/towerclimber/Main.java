package towerclimber;
import javax.swing.JFrame;

public class Main {
	public static void main(String[] args) {
        JFrame frame = new JFrame("Tower Climber Game");
        frame.setSize(400, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.add(new GamePanel());
        frame.setVisible(true);
    }

}
