package JAVA_SE_8.Features;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class streamAPI {
    public static void main(String[] args) {
        // Declaration of Stream in Collection frame works
        // For performing operation with list using stream api
        ArrayList <Integer> myList = new ArrayList<>();
//        Stream <Integer> myStream = myList.stream(); // Declaring a stream
        myList.add(1);
        myList.add(100);
        myList.add(10);
        myList.add(-1);
        myList.add(2);
        myList.add(-20);
        myList.add(100);
        myList.add(4);
        myList.add(4);
        myList.add(3);
        List<Integer> collect = myList.stream().filter(x -> x % 2 == 0).collect(Collectors.toList());
        System.out.println("Print if number is even using filter for condition");
        System.out.println(collect);

        System.out.println("Printing even number divide by 2 using map for function ");
        List <Integer> mapped = collect.stream().map(x -> x/2).collect(Collectors.toList());
        System.out.println(mapped);

        System.out.println("Removing duplicate number using distinct");
        List <Integer> distinct = mapped.stream().distinct().collect(Collectors.toList());
        System.out.println(distinct);

        System.out.println("Sorted value in ascending order");
        List<Integer> sorted = myList.stream().sorted((a,b) -> a-b).collect(Collectors.toList());
        System.out.println(sorted);

        System.out.println("Sorted value in reverse order");
        List<Integer> inverted = collect.stream().sorted().peek((x)-> System.out.println(x)).sorted((a,b)-> b-a).collect(Collectors.toList());
        System.out.println(inverted);

        System.out.println("Limit the value or skip ");
        List <Integer> limitAndSkip = myList.stream().limit(6).peek(x -> System.out.print(x)).skip(2).collect(Collectors.toList());
        System.out.println(limitAndSkip);

        long limit = Stream.iterate(0, x -> x + 1)
                .limit(100)
                .skip(1)
                .filter(x -> x%2==0)
                .map(x -> x/20+1)
                .sorted()
                .distinct().peek(System.out :: println).collect(Collectors.toList()).stream().count();
        System.out.println(limit);

        // Arrays stream Declaration
        String [] a = {"mll","cil","zebra","aax","default"};
        Stream<String>  stream = Arrays.stream(a); // Declaring stream in arrays string data type
        List<String> sorted1 = Arrays.stream(a).sorted().collect(Collectors.toList());
        System.out.println("Sorting an array using stream  API ");
        System.out.println(sorted1);


     }
}
