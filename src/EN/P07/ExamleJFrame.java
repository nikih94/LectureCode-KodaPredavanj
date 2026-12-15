package EN.P07;

import javax.swing.*;
import java.awt.*;

public class ExamleJFrame {


    public static void gridLayoutExample(){
        JFrame frame = new JFrame("Frame title");
        frame.setSize(400,300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        JPanel panel = new JPanel(new GridLayout(2,3));

        JButton b1 = new JButton("1");
        JButton b2 = new JButton("2");
        JButton b3 = new JButton("3");
        JButton b4 = new JButton("4");
        JButton b5 = new JButton("5");
        JButton b6 = new JButton("6");
        JButton b7 = new JButton("7");

        panel.add(b1);
        panel.add(b2);
        panel.add(b3);
        panel.add(b4);
        panel.add(b5);
        panel.add(b6);
        panel.add(b7);

        frame.add(panel);
    }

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
        //SwingUtilities.invokeLater(ExamleJFrame::flowLayoutExample);

//         SwingUtilities.invokeLater(ExamleJFrame::borderLayoutExample);
        SwingUtilities.invokeLater(ExamleJFrame::gridLayoutExample);

    }
}
