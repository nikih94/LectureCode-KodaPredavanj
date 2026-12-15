package EN.P07;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ColorButton extends JButton implements ActionListener {

    Ripple ripple;
    JFrame frame;
    public ColorButton(Ripple ripple, JFrame frame){
        super("Change color");
        this.ripple=ripple;
        this.frame = frame;
        this.setBackground(ripple.getForeground());
        this.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        Color newColor = JColorChooser.showDialog(frame,"Choose a color",ripple.getForeground());
        if(newColor != null){
            ripple.setColor(newColor);
            this.setBackground(newColor);
        }
    }
}
