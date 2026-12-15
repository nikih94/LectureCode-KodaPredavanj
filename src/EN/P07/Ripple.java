package EN.P07;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;

public class Ripple extends JPanel {
    private final double SCALING = 0.9;
    private BufferedImage canvas;
    private Color color;
    private int size;

    public Ripple(int height, int width){
        this.setPreferredSize(new Dimension(width, height));
        this.setBackground(Color.BLACK);
        this.color = Color.GREEN;
        this.size = 100;
    }

    public void setColor(Color color){
        this.color = color;
    }

    public void setSize(int size){
        this.size = size;
    }

    public void drawRipple(int x, int y){
        Graphics2D g2d = canvas.createGraphics();
        g2d.setColor(color);
        ripple(x,y,size,g2d);
        g2d.dispose();
        repaint();
    }

    private void ripple(int x, int y, int size, Graphics g){
        if( size < 1 ) return; // base case
        g.drawOval(x - size/2, y - size/2,size, size);
        ripple(x,y,(int) (size * SCALING),g);
    }

    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);
        g.drawImage(canvas,0,0,null);
    }

    public void newCanvas(){
        canvas = new BufferedImage(this.getWidth(),this.getHeight(),BufferedImage.TYPE_INT_RGB);
        repaint();
    }


    static void main(String[] args) {
        SwingUtilities.invokeLater(()->{
            JFrame frame = new JFrame("Ripple manager");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            Ripple ripple = new Ripple(600,800);
            frame.add(ripple);
            frame.pack();

            JPanel myPanel = new JPanel();
            ColorButton cb = new ColorButton(ripple,frame);
            myPanel.setLayout(new GridLayout(2,1));
            myPanel.add(cb);
            RandomRipple rr = new RandomRipple(ripple);
            myPanel.add(rr);
            frame.add(myPanel,BorderLayout.EAST);

            MySlider ms = new MySlider(ripple);
            frame.add(ms, BorderLayout.SOUTH);

            ripple.newCanvas();

            frame.setVisible(true);

        });
    }


}
