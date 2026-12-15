package EN.P07;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class RandomRipple extends JButton implements ActionListener {
    Ripple ripple;
    public RandomRipple(Ripple ripple){
        super("Random ripple");
        this.ripple = ripple;
        addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        Random r = new Random();
        ripple.drawRipple(r.nextInt(ripple.getWidth()),r.nextInt(ripple.getHeight()));
    }
}
