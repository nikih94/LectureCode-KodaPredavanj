package SLO.P06;

public class Box extends PostalItem{
    double width, height, depth, weight;

   // Box(){}// no-arg konstruktor
    public Box(double width, double height, double depth, double weight,double postageRate) {
        super(postageRate);
        this.width = width;
        this.height = height;
        this.depth = depth;
        this.weight = weight;
    }

    public String toString(){
       return  "box description: \nvolume: "+ getVolume()+ " \nweight: "+weight;
    }

    public double getVolume(){
        return width * height * depth;
    }

    @Override
    double getWeight() {
        return weight;
    }

    public void describeBox(){
        System.out.println("box of volume: "+ getVolume()+ " \nweight: "+weight);
    }

}
