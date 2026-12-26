package Lab3;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
public class MouseEventEg extends MouseAdapter{
    JFrame frame;
    public MouseEventEg()
    {
        frame = new JFrame("Click your mouse..");
        frame.addMouseListener(this);
        frame.setSize(300, 300);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
    
    public void mouseClicked(MouseEvent e)
    {
        JOptionPane.showMessageDialog(null, "Mouse clicked");
    }
    
    public void mousePressed(MouseEvent e)
    {
        Graphics g = frame.getGraphics();
        g.setColor(Color.BLUE);
        g.fillOval(e.getX(), e.getY(), 30, 30);
    }
    
    public void mouseReleased(MouseEvent e)
    {
        JOptionPane.showMessageDialog(null, "Mouse released");
    }
    
    public static void main(String[] args) {
        MouseEventEg m = new MouseEventEg();
    }
}
