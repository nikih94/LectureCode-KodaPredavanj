package EN.P06;

public class MethodOverloading {

    public static void test(){
        System.out.println("No params");
    };
    public static void test(int a){
        System.out.println("a: " +a);
    }
    public static double test(double a){
        System.out.println("a: " +a);
        return a;
    }


    static void main() {
        test();
        test(55);
        test(60.7);
        float f = 3.3f;
        test(f);
    }


}
