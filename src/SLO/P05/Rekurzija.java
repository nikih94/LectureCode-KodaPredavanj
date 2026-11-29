package SLO.P05;

import javax.swing.plaf.synth.SynthOptionPaneUI;
import java.lang.classfile.attribute.SourceDebugExtensionAttribute;

public class Rekurzija {

    static void main(String[] args) {
        //rek(1_000_000);

        System.out.println(sumDig(8703));
        System.out.println(sumDig(1000001));
        System.out.println(fakt(5));
        System.out.println(fakt(6));
        System.out.println(fakt(10));

        System.out.println(powa(2,4));
        System.out.println(powa(2,8));
        System.out.println(powa(2,31));

        System.out.println("Palindromi ------------");
        System.out.println(isPalindrome("vrv"));
        System.out.println(isPalindrome("kayak"));
        System.out.println(isPalindrome("NEVERODDOReVEN"));
        System.out.println(isPalindrome("banana"));
        System.out.println("Fibonacci ---------");
        for (int i = 0; i < 10; i++) {
            System.out.print(fib(i) + " ");
        }
        System.out.println();
        System.out.println("Ackermann -----");
        System.out.println(ack(2,2));
        System.out.println(ack(3,3));
        System.out.println(ack(4,0));
        //System.out.println(ack(4,1));
        //System.out.println(ack(4,2));
        System.out.println("Climb -----------");
        System.out.println(climb(4,2));
    }

    public static int climb(int h, int s){
        if( h < 0 ) return 0;
        if( h == 0 ) return 1;
        int waysToClimb = 0;
        for (int i = 1; i <= s; i++) {
            waysToClimb += climb(h - i, s);
        }
        return waysToClimb;
    }

    public static int ack(int m, int n){
        if( m == 0 ) return n+1;
        if( n==0 ) return ack(m-1,1);
        return ack(m-1, ack(m , n-1 ));
    }

    public static int fib(int n){
        if( n < 2 ) return n;
        return fib(n-1) + fib(n-2);
    }


    public static boolean isPalindrome(String s){
        if( s.length() < 2 ) return true;//ustavitveni pogoj
        if( Character.toLowerCase(s.charAt(0)) != Character.toLowerCase( s.charAt(s.length()-1)) ) return false;
        String manjsiProblem = s.substring(1, s.length()-1);
        return isPalindrome(manjsiProblem);
    }

    public static void rek(int n){
        if( n < 0 ) return;
        System.out.println(n);
        rek(n-1);
    }

    public static int sumDig(int n){
        if( n < 10 ) return n;
        return n % 10 + sumDig(n/10);
    }

    public static int fakt(int n){
        if(n <= 0) return 1; //ustavitveni pogoj
        return n * fakt(n-1);
    }

    public static int powa(int b, int c){
        if( c == 0 ) return 1; //ustavitveni pogoj
        return b * powa(b,c-1);
    }


}
