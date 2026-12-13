package SLO.P06;

public class Preoblaganje {

    static void test(){
        System.out.println("Moj prvi test");
    }
    static void test(int a){
        System.out.println("Test: "+a);
    }
    static int test(double a){
        System.out.println("Test: "+a);
        return (int) a;
    }
    static void main(String[] args) {
        test();
        test(5);
        int x = test(5.0);
        float f = 3.3f;
        test(f);
    }


}
