package EN.P07;

import javax.swing.*;
import java.awt.*;

public class ExamleJFrame {


    public static void borderLayoutExample(){
        // Create a new JFrame with the title "BorderLayout Example"
        JFrame frame = new JFrame("BorderLayout Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);

        // Create five buttons for each region of the BorderLayout
        JButton northButton = new JButton("North");
        JButton southButton = new JButton("South");
        JButton eastButton = new JButton("East");
        JButton westButton = new JButton("West");
        JButton centerButton = new JButton("Center");

        JButton replace = new JButton("This is replacing the center");

        // Add the buttons to the frame, specifying their position in the layout
        frame.add(northButton, BorderLayout.NORTH);
        frame.add(southButton, BorderLayout.SOUTH);
        frame.add(eastButton, BorderLayout.EAST);
        frame.add(westButton, BorderLayout.WEST);
        frame.add(centerButton);
        frame.add(replace);
        //frame.pack();
        frame.setVisible(true);
    }

    public static void flowLayoutExample(){

        JFrame frame = new JFrame("Frame title");
        frame.setSize(400,300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        JButton b1= new JButton("some text");
        JButton b2 = new JButton("some more text");
        JButton b3 = new JButton("even some more text");
        JButton b4 = new JButton("very loooooooooooooooooooooong text");

        panel.add(b1);
        panel.add(b2);
        panel.add(b3);
        panel.add(b4);

        frame.add(panel);
        frame.pack();

    }

    public static void myGUI(){
        JFrame frame = new JFrame("Frame title");
        frame.setSize(400,300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        JButton b = new JButton();
        b.setText("My button");
        b.setBackground(Color.CYAN);

        frame.add(b);

        JButton b2 = new JButton("My second Button!!!");
        b2.setBackground(Color.RED);
        frame.add(b2,BorderLayout.NORTH);
        //frame.pack();
    }

    static void main() {
        SwingUtilities.invokeLater(ExamleJFrame::borderLayoutExample);
    }
}
