package SLO.P06;

import java.util.Scanner;

public class Dispatch {
    static class A {
        void callMe() {
            System.out.println("A's called method");
        } }
    static class B extends A {
        // override callMe()
        void callMe() {
            System.out.println("B's called method");
        } }
    static class C extends A {
        // override callMe()
        void callMe() {
            System.out.println("C's called method");
        } }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number from 1 to 3");
        int choice = sc.nextInt();
        A r; // reference is of type A

        if (choice == 1)
            r = new A();
        else if (choice == 2)
            r = new B();
        else
            r = new C();

        r.callMe();// method call depends the object type
    } }
