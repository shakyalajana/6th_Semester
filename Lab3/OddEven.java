package Lab3;
import javax.swing.*;
import java.awt.event.*;

public class OddEven extends JFrame {

    JLabel lbl;
    JTextField txt;
    JFrame frame;

    public void form() {

        lbl = new JLabel("Enter a number:");
        txt = new JTextField(10);

        JLabel result = new JLabel("Result will be displayed here");

        lbl.setBounds(30, 30, 120, 25);
        txt.setBounds(150, 30, 150, 25);
        result.setBounds(30, 90, 350, 30);

        frame = new JFrame("Odd and Even Sum");
        JPanel p = new JPanel();

        p.setLayout(null);

        p.add(lbl);
        p.add(txt);
        p.add(result);

        // Using KeyAdapter
        txt.addKeyListener(new KeyAdapter() {

            // Calculate sum of odd numbers when key is pressed
            public void keyPressed(KeyEvent e) {

                try {

                    int num = Integer.parseInt(txt.getText());

                    int sum = 0;

                    for (int i = 1; i <= num; i += 2) {
                        sum = sum + i;
                    }

                    result.setText(
                        "Sum of odd numbers: " + sum
                    );

                } catch (NumberFormatException ex) {

                    result.setText("Enter a valid number");
                }
            }

            // Calculate sum of even numbers when key is released
            public void keyReleased(KeyEvent e) {

                try {

                    int num = Integer.parseInt(txt.getText());

                    int sum = 0;

                    for (int i = 2; i <= num; i += 2) {
                        sum = sum + i;
                    }

                    result.setText(
                        "Sum of even numbers: " + sum
                    );

                } catch (NumberFormatException ex) {

                    result.setText("Enter a valid number");
                }
            }
        });

        frame.add(p);

        frame.setSize(450, 200);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    public static void main(String args[]) {

        OddEven obj = new OddEven();
        obj.form();
    }
}

