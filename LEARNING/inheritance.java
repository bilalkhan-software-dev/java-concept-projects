package LEARNING;
class Base {
    Base(){
        System.out.println("I am a constructor ");
    }
}
class Derived extends Base{
    public int x = 34;
    Derived(){
        System.out.println("I am derived class constructor ");
        System.out.println(x);
    }
}

class Base1 {
   Base1(){
        System.out.println("I am a BASE1 class Constructor");
    }
    Base1(int x){   // Single argument constructor
        System.out.println("The am an overloaded constructor with  value of x is :" + x);
    }
    Base1(int x,int  y){    //  Double argument constructor
        System.out.println("The divide value is : " + x/y);
    }
}

class Derived1 extends Base1{
    Derived1(){
//        super(5);
        System.out.println("I am a Derived1 class constructor derived from Base1 class ");
    }
    Derived1(int x ,int y){   // double argument constructor
        super(x,y);    // Calling single argument method constructor
            System.out.println("The Derived1 value OF y is " + y);
    }
}
class Child extends Derived1{
    Child(){
        System.out.println("I am Child class constructor derived from  Derived1 ");
    }
    Child(int x ,int y , int z){  // Triple argument constructor
        super(x,y);   // Calling double argument constructor
        System.out.println("The am overloaded constructor with value of z is : " + z);
    }
}

class phone  {
    public void  calling(){
        System.out.println("Its phone used for calling ");
    }
    public void msg(){
        System.out.println("Its phone you can used it for message");
    }
    public void simpleGame(){
        System.out.println("Its a phone , You cannot play a 3D games ");
    }
}
class smartphone extends phone{
    public void  calling(){
        System.out.println("Its android Smartphone used for calling ");
    }
    public void msg(){
        System.out.println("Its android Smartphone you can used it for message");
    }
    public void simpleGame(){
        System.out.println("Its a android Smartphone , You can play a 3D games ");
    }
    public void camera(){
        System.out.println("Smartphone have its own Camera");
    }
    public void music (){
        System.out.println("You can play a music in Smartphone");
    }
}

    public class inheritance {
        public static void main(String[] args) {
            // What is inheritance ?
            //  Answer  :-
            //            Inheritance is used to borrow properties
            //            and methods from an existing class
            // Declaration
            // Using  "extends" keyword
                // this keyword describes that this variable is from desired class
                // super keyword is used to where you called the method in constructor
//            Derived der = new Derived();

//                ==>    Constructor in Inheritance    <==
//            Base1 b = new Base1();
//            Derived1 d = new Derived1();
//            Child c  = new Child();

//       ==>     Dynamic method dispatch inn java      <==
//            phone samsung = new smartphone(); // Dispatch from phone class
//            samsung.calling();  // Printing a Smartphone obj
//            samsung.msg();
//            samsung.simpleGame();
//            System.out.println("\n");
//            phone nokia = new phone();
//            nokia.calling();  // print a phone object
//            nokia.msg();
//            nokia.simpleGame();

//                  ==>     Problem      <==


            }
        }

