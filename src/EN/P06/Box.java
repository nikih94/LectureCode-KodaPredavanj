package EN.P06;

public class Box extends PostalItem {
    double width, height, depth, weight;

    //Box(){} // no-argument constructor
    public Box(double width, double height, double depth, double weight,double postageRate) {
        super(postageRate);
        this.width = width;
        this.height = height;
        this.depth = depth;
        this.weight = weight;
    }



    public double getVolume(){
        return width * depth * height;
    }

    @Override
    double getWeight() {
        return weight;
    }

    public void describeBox(){
        System.out.println("Box of voloume: " + getVolume() +
                ", weight: " + weight);
    }

}
