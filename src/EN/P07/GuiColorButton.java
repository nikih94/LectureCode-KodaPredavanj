package EN.P07;

import javax.swing.*;

public class GuiColorButton extends JFrame {

    public GuiColorButton(){
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(400,300);

        JButton button = new JButton("\u1F60");
        this.add(button);
        button.addActionListener(new ColorEventHandler());

        this.setVisible(true);
    }

    static void main() {
        SwingUtilities.invokeLater(()->{
            new GuiColorButton();
        });
    }

}
