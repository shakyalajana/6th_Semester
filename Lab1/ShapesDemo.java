package Lab1;


import javax.swing.*;
import java.awt.*;

public class ShapesDemo extends JPanel {
    @Override
    protected void paintComponent(Graphics g) {

    super.paintComponent(g);

        // Draw a line
        g.setColor(Color.BLACK);
        g.drawLine(30, 30, 200, 30);

        // Draw a rectangle
        g.setColor(Color.BLUE);
        g.drawRect(30, 60, 150, 80);

        // Draw an oval
        g.setColor(Color.RED);
        g.drawOval(220, 60, 150, 80);

        // Draw a circle (oval with equal width and height)
        g.setColor(Color.GREEN);
        g.fillOval(120, 170, 100, 100);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Shapes Demo");
        frame.add(new ShapesDemo());
        frame.setSize(420, 350);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
