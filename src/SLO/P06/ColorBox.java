package SLO.P06;

public class ColorBox extends Box {
    String color;

    public ColorBox(double w, double h, double d, double weight, String color,double postageRate){
        super(w,d,h,weight,postageRate); // klicem konstrukto super razreda
        this.color = color;
    }
    @Override
    public void describeBox(){
        super.describeBox();
        System.out.println("Barva: "+color);
    }
}
