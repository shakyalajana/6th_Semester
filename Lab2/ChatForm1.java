package Lab2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import javax.swing.border.Border;
public class ChatForm1 implements ActionListener{
    JLabel l1;
    JTextField txt;
    JButton send;
    JButton reset;
    JTextArea ta;
    JMenu m1, m2, m3, m4;
    JMenuItem m11, m12, m13, m21, m22, m31, m32;
    JMenuBar mb;
    JFrame f;
    File file;
    public void createForm()
    {
        mb = new JMenuBar();
        m1 = new JMenu("File");
        m2 = new JMenu("View");
        m3 = new JMenu("Settings");
        m4 = new JMenu("Help");
        
        m11 = new JMenuItem("Open");
        m11.addActionListener(this);
        m12 = new JMenuItem("Save As");
        m12.addActionListener(this);
        m13 = new JMenuItem("Close");
        m13.addActionListener(this);
        
        m21 = new JMenuItem("Standard View");
        m22 = new JMenuItem("Custom View");
        
        m31 = new JMenuItem("Connection Settings");
        m32 = new JMenuItem("User Settings");
        
        m1.add(m11);    m1.add(m12);    m1.add(m13);
        m2.add(m21);    m2.add(m22);
        m3.add(m31);    m3.add(m32);
        mb.add(m1);     mb.add(m2); mb.add(m3);
        
        JPanel p = new JPanel();
        l1 = new JLabel("Enter text:");
        txt = new JTextField(15);
        send = new JButton("Send");
        send.addActionListener(this);
        reset = new JButton("Reset");
        reset.addActionListener(this);
        p.add(l1);
        p.add(txt);
        p.add(send);
        p.add(reset);
        
        Border blackline = BorderFactory.createEmptyBorder(5, 5, 5, 5);
        p.setBorder(blackline);
        p.setBorder(BorderFactory.createTitledBorder("Chat"));
        
        ta = new JTextArea();
        ta.setLineWrap(true);
        ta.setEditable(false);
        ta.setForeground(Color.magenta);
        Font font = new Font("Dotum", Font.ITALIC, 25);
        ta.setFont(font);
        
        f = new JFrame("Chat Frame");
        f.setJMenuBar(mb);
        f.getContentPane().add(BorderLayout.CENTER, ta);
        f.getContentPane().add(BorderLayout.SOUTH, p);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setSize(600, 400);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }
    
    public static void main(String args[])
    {
        ChatForm1 chat = new ChatForm1();
        chat.createForm();
    }
    
    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource().equals(send))
        {
            if(send.getText() != "") {
                ta.append(" " +txt.getText()+ "\n");
                clear();
            }
        }
        if(e.getSource().equals(reset))
        {
            txt.setText("");
        }
        if(e.getSource().equals(m11))
        {
            JFileChooser chooser = new JFileChooser();
            chooser.showOpenDialog(f);
        }
        
        if(e.getSource().equals(m12))
        {
            JFileChooser fileChooser = new JFileChooser();
            int option = fileChooser.showSaveDialog(f);
            if(option == JFileChooser.APPROVE_OPTION)
            {
                file = fileChooser.getSelectedFile();
                //create;
            }
        }
        
        if(e.getSource().equals(m13)) {
            System.exit(0);
        }
        
    }
    public void clear() {
        txt.setText("");
    }
    
    public void create() throws IOException {
        if(!file.exists())
            file.createNewFile();
        else
            JOptionPane.showMessageDialog(f, "File already exists");
    }
}
