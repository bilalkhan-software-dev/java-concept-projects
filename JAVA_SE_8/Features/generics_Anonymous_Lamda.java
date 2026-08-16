package JAVA_SE_8.Features;

import java.util.ArrayList;

class generic <T, V>{
    private T id ;
    private V name ;

    public generic(T id, V name) {
        this.id = id;
        this.name = name;
    }
    @Override
    public String toString() {
        return id + " " + name + "\n";
    }
}

interface anonymousClassDemo{
    public void hi ();
    public void hihello ();
}
class alternate implements anonymousClassDemo{

    @Override
    public void hi() {
        System.out.println("Hi ");
    }

    @Override
    public void hihello() {
        System.out.println("Hello");
    }
}
class  lambdaExpression implements lambdaExp{
    public int s ;
    public int lol  ;
    public lambdaExpression(int a , int b){
        this.s = a ;
        this.lol = b ;
    }
    public int calSum(){
        return this.s + this.lol ;
    }

    @Override
    public void sum(int a, int b) {

    }
}

        interface lambdaExp {
    public  void sum(int a, int b);
        }

//     default void greet (){
//         System.out.println("I am good");
//     };
//    default  void morning (){
//        System.out.println("I am so happy ");
//    };
//        }
public class generics_Anonymous_Lamda {
    public static void main(String[] args) {
        ArrayList<generic> l = new ArrayList<>();
        l.add(new generic<>(1, "sfsf"));
        l.add(new generic<>("Bilal ", "Khan"));
        l.forEach((n)->
        {
            System.out.print("Using lambda for each :  " + n);
        });
//        System.out.println(l);
//        for (generic I : l){
//            System.out.print(I);
//        }
        anonymousClassDemo a = new anonymousClassDemo() {
            @Override
            public void hi() {
                System.out.println("hi i am");
            }

            @Override
            public void hihello() {
                System.out.println("Hello i am ");
            }
        };
            a.hi();
            a.hihello();
            alternate a1 = new alternate();
            a1.hi();
            a1.hihello();

            lambdaExp a3 = (firstValue , secondValue)-> {
                System.out.println("The sum using lambda is : " + firstValue + secondValue);;
            };
            a3.sum(10, 1000);


    }
}
