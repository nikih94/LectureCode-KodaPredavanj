package SLO.P06;

public class ShippingBox extends Box implements Shippable {

    String shippingAddress;

    public ShippingBox(double width, double height, double depth, double weight, double postageRate, String shippingAddress) {
        super(width, height, depth, weight, postageRate);
        this.shippingAddress = shippingAddress;
    }

    @Override
    public void printShippingLabel() {
        System.out.println(shippingAddress);
    }
}
