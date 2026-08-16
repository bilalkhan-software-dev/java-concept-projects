package JAVA_SE_8.Features;

import java.util.function.Predicate;

public class Predicting_Operators {
    public static void main(String[] args) {
        // Predicate -> is used for check condition and returns true or false  and always with lambda expression ;
                    // use test
        Predicate <Integer> condition = (x) -> x<10000;
        System.out.println("Predicate is a boolean valued function ");
        System.out.println(  condition.test(10000000));



        // and in predicate java
        Predicate <String> startsWithLetter = (x) ->  x.toLowerCase().charAt(0) == 'b';
        Predicate <String> endsWithLetter = x -> x.toLowerCase().charAt(x.length() -1) == 'n' ;
        System.out.println(endsWithLetter.test("Khan"));
        System.out.println(startsWithLetter.test("Bilal"));
        System.out.println("Using  and in predicate : " + startsWithLetter.and(endsWithLetter).test("Hilal Khan"));

        // or in predicate in java
        System.out.println("Using or : " + startsWithLetter.or(endsWithLetter).test("Hilal Khan"));

        // negate in predicate java  use for reverse value
        System.out.println("Using negate : " + startsWithLetter.or(endsWithLetter).negate().test("Bilal Khan"));

        // isEqual check equality  (static method)
        Predicate <Object> pre = Predicate.isEqual("Bilal Bin Aslam Bin Ahmad Khan");
        System.out.println("Using isEqual : " + pre.test("Bilal Bin Aslam Bin Ahmad Khan"));






    }
}
