package EN.P06;

public class MainInstanceOf {


    static void main(String[] args) {

        Box[] boxes = new Box[3];
        boxes[0] = new Box(3,4,5,10,0.2);
        boxes[1] = new ColorBox(2,2,2,20,"blue",0.3);
        boxes[2] = new ShippingBox("LA, 3",3,3,3,15,0.4);


        for (Box x : boxes){
            x.describeBox();
            System.out.println("--------");

            if(x instanceof Shippable){
                ((Shippable) x).printShippingLabel();
            }
            if(x instanceof ShippingBox){
                ShippingBox sb =(ShippingBox) x;
                sb.printShippingLabel();
            }
        }


        System.out.println(boxes[2]);

        try {
            ShippingBox sb2 = (ShippingBox) ((ShippingBox) boxes[2]).clone();
            sb2.printShippingLabel();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }


    }
}
