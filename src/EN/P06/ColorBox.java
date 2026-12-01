package EN.P06;

public class ColorBox extends Box{

    String color;

    public ColorBox(double width, double height , double depth, double weight, String color, double postageRate){
        super(width, height, depth, weight, postageRate);
        this.color = color;
    }
    @Override
    public void describeBox(){
        super.describeBox();
        System.out.println("Color box, of color: "+color);
    }


}
