package LEARNING;

//Inheritance in Interface
interface mylook{
    void color();
    void jawline();
    void faceShape();
}
interface bodyShape extends mylook{
    void height();
    void weight();
}

class mydetail implements bodyShape{
    @Override
    public void color(){
        System.out.println("My color is light brown ");
    }
    @Override
    public void jawline(){
        System.out.println("My jawline is good not sharp");
    }
    @Override
    public void faceShape(){
        System.out.println("My face Shape is Oval");
    }
    @Override
    public void height(){
        System.out.println("My height is about 5.0 ft as expected not accurate");
    }
    @Override
    public void weight(){
        System.err.println("My weight is 46 kg and I am slim");
    }
}
//     Problem  in default class and methods

interface BasicAnimal{
    void eat();
    void sleep();
}
class Monkey{
    void jump(){
        System.out.println("Monkey is a animal that jumping too much");
    }
    void bite(){
        System.out.println("Monkey can bite is someone disturb him");
    }
}
class Human extends Monkey implements BasicAnimal{
    public void eat(){
        System.out.println("All animal is eating ");
    }
    public void sleep(){
        System.out.println("All animal are sleeping  but some of them sleep atnight");
    }
}

abstract class Telephone{
    abstract void ring();
    abstract void lift();
    abstract void discount();
}

class SmartPhone5 extends Telephone {
    void camera(){
        System.out.println("The Smartphone has its own camera");
    }
    void touchAbility(){
        System.out.println("Smartphone provide touch ability");
    }
    void ring(){
        System.out.println("The phone is ringing ...");
    }
    void lift(){
        System.out.println("Someone calling you pick the phone");
    }
    void discount (){
        System.out.println("Disconnect the call ....");
    }
}

public class problemClasses {
    public static void main(String[] args) {
        // Inheritance in Interface means extend
        mydetail Bilal = new mydetail();
     /*  * Bilal.color();
        Bilal.faceShape();
        Bilal.jawline();
        Bilal.height();
        Bilal.weight();
      */


        //         Problem in default and class methods
//         Human hm  =  new Human();
//         hm.bite();
//         hm.eat();
//         hm.jump();
//         hm.sleep();

        //  Monkey polymorphism Human class
//      /   Monkey k = new Human();
//      /   k.bite();
//         k.jump();

        SmartPhone5 nokia3310 = new SmartPhone5();
        nokia3310.ring();
        nokia3310.lift();
        nokia3310.discount();
        nokia3310.camera();
        nokia3310.touchAbility();


    }

}

