package JAVA_SE_8.Features;


import java.util.function.*;

public class BiPredicateBiFunctionBiConsumer {
    public static void main(String[] args) {
        // In predicate , we pass just one argument in some cases if we want to pass two argument then using BiPredicate
        BiPredicate <Integer , Integer> biPredicate = (x,y) -> x%2==0 && y%2==0;
        BiPredicate <String , Integer> biPredicate1 = (x,y) -> x.length() == y;
        System.out.println("Using BiPredicate : " + biPredicate.test(1,4));
        System.out.println("Using BiPredicate  : " + biPredicate1.test("Bilal" , 5));


        // In Function , we pass just one argument in some cases if we want to pass two argument then using BiFunction
           //  first two is input type and the third is return type
        BiFunction<String ,String , Integer> biFunction = (x,y)->x.length() + y.length();
        System.out.println("Using BiFunction : " + biFunction.apply("Bilal", "Khan"));

        // Unary Operator
        UnaryOperator<String> unaryOperator = String :: toLowerCase;
        System.out.println("Unary Operator is used in Function when input and output type is same : " + unaryOperator.apply("Bilal Khan"));

        // Binary Operator
        BinaryOperator<Integer> binaryOperator = (x,y) -> {
            int result = x + y * 45;
                return result ;
        };
        System.out.println("Binary Operator is using with BiFunction when two input and third output arguments are same : " + binaryOperator.apply(3,5));

        // In Consumer , we pass just one argument in some cases if we want to pass two argument then using BiConsumer
        BiConsumer<String , String> biConsumer = (str, str1) -> System.out.println("Using BiConsumer : " + str.toUpperCase() + " " + str1.toUpperCase() );


        biConsumer.accept("Bilal" , "Khan");
    }
}
