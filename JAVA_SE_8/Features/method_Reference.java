package JAVA_SE_8.Features;

class Demo{
    public Demo(){
        System.out.println("Hello -> I am a constructor");
    }
    public static void printNum(){
        for (int i=0; i<10; i++){
            System.out.println("This is even order " + (i*2));
        }
    }
    public void sum(){
       int   a = 10 ;
       int   b = 0;
        System.out.println( "The sum is : "+ ( a+b));
    }

}
@FunctionalInterface
interface showNum{
    public void doAny();
}
public class method_Reference {
    public static void main(String[] args) {
//        Types of Reference
        //  static method
        // constructor
        // instances method of particular objects (non-static method)

//        1 -- implementing interface with this static method
//        className :: methodName
        showNum m = Demo :: printNum;
        m.doAny();


//        non-static method
//        create object of class then pass object name :: methodName
        Demo my = new Demo();
        showNum l = my :: sum;
        l.doAny();

        System.out.println("Using Thread");
        Runnable r =  Demo :: printNum;
        Thread d = new Thread(r);
        d.start();

//        Using Constructor
//        className :: new
        showNum i = Demo :: new ;
        i.doAny();



    }
}
