package SLO.P04;

public class Main {

    static void main() {
        String s ="banana";

        String prazen = "";
        String prazen2 = new String();

        System.out.println(s + prazen + prazen2);

        char[] znaki = {'k','r','u','h'};
        String kruh = new String(znaki);
        System.out.println(kruh + ", dolzina niza: " + kruh.length() );

        int starost = 9;
        String sk = "On je star " + starost + " let.";
        System.out.println(sk); // izhod: On je star 9 let.
        System.out.println(sk.charAt(1)); // vrne znak na indeksu 1 v nizu
        System.out.println(sk.charAt(11));
        System.out.println(sk.charAt(6));
        int index = sk.indexOf('9');
        System.out.println(sk.charAt(index));


        String s1 = "Hello";
        String s2 = "Hello";
        String s3 = new String("Hello");

        System.out.println(s1 == s2);// primerja referenco na niz
        System.out.println(s1 == s3);// primerja referenco na niz
        System.out.println(s1.equals(s3)); // primerja vsebino niza

        String text = "Hello hello world!";
        String w1 = text.substring(0,5);
        System.out.println(w1);
        String w2 = text.substring(6,11);
        System.out.println(w2);
        String w3 = text.substring(12);
        System.out.println(w3);

        String[] besede = text.split(" ");
        System.out.println(besede[0]);
        System.out.println(besede[1]);
        System.out.println(besede[2]);




    }
}
