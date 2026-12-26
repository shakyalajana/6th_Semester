/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lab3;


import java.awt.Color;
import java.awt.Font;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.JFrame;
import javax.swing.JTextArea;

public class KeyAdapterEx {

    String line1 = "";
    JTextArea txtarea;

    public void form() {

        txtarea = new JTextArea(10, 15);
        txtarea.setText("Press any key on keyboard");
        txtarea.setEnabled(false);
        txtarea.setBackground(Color.BLUE);
        txtarea.setForeground(Color.WHITE);
        txtarea.setFont(new Font("Arial", Font.BOLD, 14));

        JFrame frame = new JFrame("KeyEvent Example...");

        frame.add(txtarea);

        // Using KeyAdapter
        frame.addKeyListener(new KeyAdapter() {

            public void keyPressed(KeyEvent e) {

                line1 = "Key pressed: " + e.getKeyChar();
                setLine();
            }

            public void keyReleased(KeyEvent e) {

                line1 = "Key released: " + e.getKeyChar();
                setLine();
            }

            public void keyTyped(KeyEvent e) {

                line1 = "Key typed: " + e.getKeyChar();
                setLine();
            }
        });

        frame.setSize(400, 200);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        frame.setFocusable(true);
        frame.requestFocusInWindow();
    }

    public void setLine() {

        txtarea.setText(line1);
    }

    public static void main(String args[]) {

        KeyAdapterEx d = new KeyAdapterEx();
        d.form();
    }
}

