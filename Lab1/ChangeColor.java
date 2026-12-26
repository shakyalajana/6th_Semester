package Lab1;



import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class ChangeColor implements ActionListener {

    JFrame frame;
    JPanel p1, p2, p3, p4, p5, p6;
    JButton b1, b2, b3, b4, b5, b6;
    Color color;

    public void changeColor() {

        JLabel l1 = new JLabel("Panel 1");
        JLabel l2 = new JLabel("Panel 2");
        JLabel l3 = new JLabel("Panel 3");
        JLabel l4 = new JLabel("Panel 4");
        JLabel l5 = new JLabel("Panel 5");
        JLabel l6 = new JLabel("Panel 6");

        p1 = new JPanel();
        p2 = new JPanel();
        p3 = new JPanel();
        p4 = new JPanel();
        p5 = new JPanel();
        p6 = new JPanel();

        p1.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        p2.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        p3.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        p4.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        p5.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        p6.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        
        b1 = new JButton("Button 1");
        b2 = new JButton("Button 2");
        b3 = new JButton("Button 3");
        b4 = new JButton("Button 4");
        b5 = new JButton("Button 5");
        b6 = new JButton("Button 6");

        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);
        b5.addActionListener(this);
        b6.addActionListener(this);
        
        p1.setLayout(null);
        p2.setLayout(null);
        p3.setLayout(null);
        p4.setLayout(null);
        p5.setLayout(null);
        p6.setLayout(null);

        l1.setBounds(110, 20, 100, 30);
        b1.setBounds(70, 60, 110, 30);

        l2.setBounds(110, 20, 100, 30);
        b2.setBounds(70, 60, 110, 30);

        l3.setBounds(110, 20, 100, 30);
        b3.setBounds(70, 60, 110, 30);

        l4.setBounds(110, 20, 100, 30);
        b4.setBounds(70, 60, 110, 30);

        l5.setBounds(110, 20, 100, 30);
        b5.setBounds(70, 60, 110, 30);

        l6.setBounds(110, 20, 100, 30);
        b6.setBounds(70, 60, 110, 30);

        p1.add(l1);
        p1.add(b1);

        p2.add(l2);
        p2.add(b2);

        p3.add(l3);
        p3.add(b3);

        p4.add(l4);
        p4.add(b4);

        p5.add(l5);
        p5.add(b5);

        p6.add(l6);
        p6.add(b6);

        frame = new JFrame("Change Color");
        frame.setLayout(new GridLayout(3, 2));

        frame.add(p1);
        frame.add(p2);
        frame.add(p3);
        frame.add(p4);
        frame.add(p5);
        frame.add(p6);

        frame.setSize(500, 500);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {

        color = JColorChooser.showDialog(frame, "Choose a color", Color.WHITE);

        if (color == null)
            return;

        if (e.getSource() == b1)
            p1.setBackground(color);
        else if (e.getSource() == b2)
            p2.setBackground(color);
        else if (e.getSource() == b3)
            p3.setBackground(color);
        else if (e.getSource() == b4)
            p4.setBackground(color);
        else if (e.getSource() == b5)
            p5.setBackground(color);
        else if (e.getSource() == b6)
            p6.setBackground(color);
    }

    public static void main(String args[]) {

        ChangeColor c = new ChangeColor();
        c.changeColor();
    }
}