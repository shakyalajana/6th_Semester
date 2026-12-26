package Lab1;


import javax.swing.*;
import java.awt.*;

public class FontStylesDemo extends JPanel {

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setFont(new Font("Arial", Font.PLAIN, 22));
            g.drawString("This is Plain Text", 50, 70);

            // Bold Text
            g.setFont(new Font("Arial", Font.BOLD, 22));
            g.drawString("This is Bold Text", 50, 130);

            // Italic Text
            g.setFont(new Font("Serif", Font.ITALIC, 22));
            g.drawString("This is Italic Text", 50, 190);

            // Bold Italic Text
            g.setFont(new Font("Serif", Font.BOLD | Font.ITALIC, 22));
            g.drawString("This is Bold Italic Text", 50, 250);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Font Styles Demo");
        frame.add(new FontStylesDemo());
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
