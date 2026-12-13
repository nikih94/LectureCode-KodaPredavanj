package SLO.P06;

public class Main {

    static void main() {
        Box x = new Box(3,3,3,10,0.3);
        x.describeBox();

        ColorBox cb = new ColorBox(5,5,5,5,"red",0.4);

        System.out.println("Volumen: "+cb.getVolume());
        cb.describeBox();

        //PostalItem pi = new PostalItem(); to ni dobro!

        System.out.println("Postnina za skatlo: "+x.calculatePostage());
        System.out.println("Postnina za barvnato skatlo: "+cb.calculatePostage());

        //Shippable sh = new Shippable(); ni moc!

        ShippingBox sb = new ShippingBox(2,2,2,2,0.3,"Koper 6000, Kettejeva 8");
        sb.printShippingLabel();
        sb.describeBox();
        System.out.println("Postnina za skatlo: "+sb.calculatePostage());
    }
}
