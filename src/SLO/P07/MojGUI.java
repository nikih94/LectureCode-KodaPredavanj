package SLO.P07;

import javax.swing.*;
import java.awt.*;

public class MojGUI {

    public static void prviFrame(){
        JFrame frame = new JFrame("Moj prvi JFrame");
        frame.setSize(400,300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setVisible(true);
    }

    public static void gumbi(){
        JFrame frame = new JFrame("Moj prvi JFrame");
        frame.setSize(400,300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Button b1 = new Button("Prvi gumb AWT");
        //b1.setText("Moj prvi gumb");
        //b1.setBackground(Color.BLUE);

        frame.add(b1); // postavi gumb na JFrame

        JButton b2 = new JButton("Moj drugi gumb!!!");
        //b2.setBackground(Color.LIGHT_GRAY);
        frame.add(b2,BorderLayout.SOUTH);

        frame.setVisible(true);
    }


    static void main(String[] args) {
        SwingUtilities.invokeLater(() -> gumbi());
    }

}
