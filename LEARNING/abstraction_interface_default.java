package LEARNING;

import java.util.Scanner;

/**
 * abstract class shape{
 * int length;
 * int height;
 * public void name(){
 * System.out.println("What is your shape");
 * }
 * public abstract void  circle(int l , int h);
 * public abstract void rectangle();
 * public abstract void square();
 * }
 * class Circle2 extends shape{
 *
 * @Override public void circle(int n , int m) {
 * this.length = n;
 * this.height = m;
 * System.out.println("This is circle");
 * } public int areaOfCitcle(){
 * return this.length* this.height ;
 * }
 * public void rectangle() {
 * <p>
 * System.out.println("This is rectangle");
 * }  public void square() {
 * System.out.println("This is square");
 * }
 * //    public abstract void rhombus();
 * }
 * abstract class dab extends shape{
 * public void rhombus(){
 * System.out.println("This is rhombus");
 * }
 * }
 */

// interface and multiple interface practice
interface android {
    public void ring();

    public void vibrating();

    public void calling();
}

interface ipad {
    void large();

    void goodGame();
}

class Smart implements android, ipad {
    @Override
    public void ring() {
        System.out.println("Your phone is ringing  .... ");
    }

    @Override
    public void calling() {
        System.out.println("Call Bilal ! ");
    }

    @Override
    public void vibrating() {
        System.out.println("Your phone is vibrating ");
    }

    @Override
    public void large() {
        System.out.println("Ipad have large screen ");
    }

    @Override
    public void goodGame() {
        System.out.println("Ipad provide good gaming experience");
    }
}

// default method practice
class Car {
    void name() {
        System.out.println("I named my car is BK_QA");
    }

    void brand() {
        System.out.println("My car brand is Audi");
    }
}

interface detailCar {
    private void carManufacturingDate() {   // Here we use private for updating in default method
        System.out.println("This car was made in 2024");
    }

    default void speed() {
//        carManufacturingDate();
        System.out.println("The car speed is 2200km/h ");
    }

    default void engine() {
        carManufacturingDate();
        System.out.println("The car engine 2024 model with 2200 horse power");
    }
}

class RacingCar extends Car implements detailCar {
    RacingCar(int speed) {
        System.out.println("The super car speed is  : " + speed);
    }
}

public class abstraction_interface_default {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //    ==>  Abstract class and Methods <==   //
//         Abstract can't make it object However its method make object with other class
//        shape c = new shape()   // Throw error bcs of abstract class
        /*       Circle2 c = new Circle2(); */
        /*       c.circle(1,4); */
//        System.out.println(c.areaOfCircle());

        //   ==> Interfaces  <==  //
        /* *
        Smart sq = new Smart();
        sq.calling();
        sq.vibrating();
        sq.ring();
        // We can also add other interface in one implements
        sq.large();
        sq.goodGame();     */

        // ==> Why multiple inheritance is not allowed in java  <== //
//          Properties of Interfaces :-
        //  1. JAVA doesn't support multiple inheritance indirectly but same thing
        //  can be done with the help of interfaces
        //  2. Interface method are public and final by default
        RacingCar f = new RacingCar(399787);
        f.brand();
        f.name();
        f.engine();
        f.speed();
    }
}

