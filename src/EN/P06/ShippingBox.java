package EN.P06;

public class ShippingBox extends Box implements Shippable, Cloneable{

    String shippingAddress;

    public ShippingBox(String shippingAddress, double width, double height, double depth, double weight, double postageRate) {
        super(width, height, depth, weight, postageRate);
        this.shippingAddress = shippingAddress;
    }


    @Override
    public void printShippingLabel() {
        System.out.println("Shipping address: "+ shippingAddress);
    }

    public String toString(){
        return shippingAddress + " postage: " + calculatePostage();
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}
