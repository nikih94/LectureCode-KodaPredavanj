package EN.P06;

public class MainBoxes {

    static void main() {
        Box b = new Box(3,3,3,45, 0.3);
        b.describeBox();

        System.out.println("Postage: "+ b.calculatePostage());

        ColorBox cb = new ColorBox(5,5,5,30,"red", 0.4);


        System.out.println("Volume: "+cb.getVolume());
        cb.describeBox();

        System.out.println("Postage: "+ cb.calculatePostage());




    }
}
