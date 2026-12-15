package EN.P07;

import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

public class MySlider extends JSlider implements ChangeListener {

    Ripple ripple;
    public MySlider(Ripple ripple){
        super(0,600,100);
        this.ripple = ripple;
        this.addChangeListener(this);
    }

    @Override
    public void stateChanged(ChangeEvent changeEvent) {
        int value = this.getValue();
        ripple.setSize(value);
    }
}
