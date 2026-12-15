package EN.P07;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class ColorEventHandler implements ActionListener {

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        System.out.println("Button clicked");
        JButton myButton = (JButton) actionEvent.getSource();
        Random r = new Random();
        myButton.setBackground(
                new Color(r.nextInt(256),
                        r.nextInt(256),
                        r.nextInt(256)));
    }
}
