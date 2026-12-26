package Lab1;


import javax.swing.*;
import java.awt.*;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class Question4 extends JFrame {

    BufferedImage img1, img2, img3;

    Question4() {

        setTitle("Display Images");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        try {
            img1 = ImageIO.read(new File("E:\\Stickers\\bepo.jpg"));
            img2 = ImageIO.read(new File("E:\\Stickers\\berries.jpg"));
            img3 = ImageIO.read(new File("E:\\Stickers\\kenma.jpg"));
        }
        catch (IOException e) {
            System.out.println("Image not found!");
        }

        add(new ImagePanel());

        setVisible(true);
    }

    class ImagePanel extends JPanel {

        public void paintComponent(Graphics g) {
            super.paintComponent(g);

            // Display first image
            if (img1 != null) {
                g.drawImage(img1, 30, 50, this);
            }

            // Display second image
            if (img2 != null) {
                g.drawImage(img2, 280, 50, this);
            }

            // Display third image with specified size
            if (img3 != null) {
                g.drawImage(img3, 530, 50, 180, 150, this);
            }
        }
    }

    public static void main(String[] args) {
        new Question4();
    }
}
