package EN.P05;

public class RecExample {

    static void main(String[] args) {
        int n = rec(10);
        System.out.println(n);
        System.out.println(sumDig(8703));
        System.out.println(fact(5));
        System.out.println(fact(10));
        System.out.println(exp(2,8));
        System.out.println(exp(2,10));
        System.out.println(isPalindrome("NEVERODDOREVEN"));
        System.out.println(isPalindrome("racecar"));
        System.out.println(isPalindrome("345678"));
        System.out.println(isPalindrome("table"));
        System.out.println("------------");
        System.out.println(fib(5));

        System.out.println(fib(6));
        System.out.println(fib(7));
        //System.out.println(fib(100));
        System.out.println("ackerman-------");
        System.out.println(ack(2,2));
        System.out.println(ack(3,3));
        System.out.println(ack(4,0));
       // System.out.println(ack(4,1));
       // System.out.println(ack(4,2));

        System.out.println("ways to climb-------");
        System.out.println(climb(4,2));
        System.out.println(climb(4,3));
        System.out.println(climb(5,2));
    }

    public static int climb(int h, int s){
        if( h < 0 ) return 0;
        if( h == 0 ) return 1;
        int waysToClimb = 0;
        for (int i = 1; i <= s ; i++) {
            waysToClimb += climb(h - i, s);
        }
        return waysToClimb;
    }

    public static int ack(int m, int n){
        if( m == 0 ) return n+1;//base case
        if(m>0 && n==0 ) return ack(m-1,1);
        return ack(m-1, ack(m,n-1));
    }

    public static int fib(int n){
        if( n <= 1 ) return n;// base case
        return fib(n-1) + fib(n -2);
    }



    public static boolean isPalindrome(String s){
        if( s.length() < 2 ) return true; // base case
        if( s.charAt(0) != s.charAt(s.length()-1)) return false; // not a palindrome
        return isPalindrome( s.substring(1,s.length()-1) );
    }

    public static int exp(int b, int c){
        if( c==0 ) return 1; //base case
        return b * exp(b, c-1); // recursive step
    }

    public static int fact(int n){
        if( n == 0) return 1;// base case
        return n * fact(n-1);
    }

    public static int sumDig(int n){
        if ( n < 10 ) return n;
        return n % 10 + sumDig(n / 10);
    }


    public static int rec(int n){
        if( n > 0 ) {
            return n + rec(n - 1);
        }
        return 0;
    }
}
