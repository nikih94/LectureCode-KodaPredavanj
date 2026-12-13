package SLO.P06;


public class PoljeSkatel {

    static void main(String[] args) {

        Object[] boxes = new Box[3];

        boxes[0] = new Box(1,2,3,4,0.1);
        boxes[1] = new ColorBox(2,2,2,2,"rdeca",0.3);
        boxes[2] = new ShippingBox(3,3,3,3,0.9,"LA, 1234");

        for (int i = 0; i < boxes.length; i++) {
            System.out.println("----- skatla: "+ i);
            Box mojBox = (Box) boxes[i];
            mojBox.describeBox();
            if(boxes[i] instanceof ColorBox){
                System.out.println("Barva skatle: "+ ((ColorBox) boxes[i]).color);
            }
            if(boxes[i] instanceof Shippable){
                ((Shippable) boxes[i]).printShippingLabel();
            }
            System.out.println(mojBox);
        }



    }

}
