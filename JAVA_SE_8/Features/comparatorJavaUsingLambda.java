package JAVA_SE_8.Features;


import java.util.*;

class comparator implements Comparator <Integer>{
    @Override
    public int compare(Integer a, Integer b) {
        return b-a;
    }
}
public class comparatorJavaUsingLambda {
    public static void main(String[] args) {
        List<Integer> myList = new ArrayList<>();
        System.out.println("Comparator in descending sort order using class  ");
        myList.add(34);
        myList.add(24);
        myList.add(54);
        myList.add(422);
        myList.add(9);
        myList.sort(new comparator());
        myList.forEach(System.out::println);

        System.out.println("Comparator in descending sort order using lambda expression");
        myList.sort((a, b) -> b - a);
        myList.forEach(System.out::println);

        System.out.println("Print Tree map in sorting order ascending order ");
        Map<Integer, String> mu = new TreeMap<>((a, b) -> a- b);
        mu.put(4, "Malaysia");
        mu.put(1, "Pakistan");
        mu.put(2, "Turkey ");

        Set<Map.Entry<Integer ,String>>l = mu.entrySet();
        for (Map.Entry <Integer, String> i : l){
            System.out.println(i.getKey() + " " + i.getValue() );
        }
    }
}


