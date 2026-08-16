package JAVA_SE_8.Features;

import java.util.Optional;
import java.util.Scanner;

public class optionalClass {
    public static void main(String[] args) {
//        Optional class is used to check value is null return true or false
        // it is used to avoid if-else statement in any class that contains thw possibility o
        // f null mostly expected in string array

//        String name = getName(1);
//        if (name != null) {
//            System.out.println(name.toUpperCase());
//        }

        Optional <String> i = GetName(4 );
        // For booleamn
        if (i.isPresent()){
            System.out.println("Using isPresent that return boolean : " + i.get());
        }


        // For type not return boolean
        i.ifPresent( System.out :: println);

        // for print if value is null to avoid if else
        System.out.println(i.orElse("Null value found"));

        // for other function or condition  o if value is null
        String o = i.orElseGet(() -> {
            System.out.println("--> Khan <--");
            return " " ;
        });

        // for performing any method with your function
        Optional <Integer>  length = i.map(x -> x.length());
        length.ifPresent(System.out :: println);

        // For throw an Exception
//        String throwException  =  i.orElseThrow(NullPointerException::new);




    }
    public static String getName (int id ){
        return "Bilal";
    }

    private static Optional<String> GetName(int id){

        //   return Optional.of(a);           // For giving value if it is not null --> if value null show exception

        //   return Optional.ofNullable(a) ; // for Checking if it null or not null --> better
        return Optional.empty();   // empty means null
    }
}
