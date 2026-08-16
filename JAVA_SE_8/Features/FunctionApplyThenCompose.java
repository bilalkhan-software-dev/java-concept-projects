package JAVA_SE_8.Features;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;


public class FunctionApplyThenCompose {
    public static void main(String[] args) {
//        Function is used to perform anything
        // use apply ,then and compose method
        Function <String , Integer > printLength = String::length;
        System.out.println(printLength.apply("Bilal khan"));

        Function <String,String > fun1 = s -> s.substring(0,3);
        System.out.println(fun1.apply("Bilal Khan"));

        // Make a program that print students id and name if it is started with the name bil
        Function <List<Students> , List<Students>> studentsThatStartsWithBil = li -> {
            List <Students> result = new ArrayList<>();
            for (Students s : li) {
                if (fun1.apply(s.getName()).equalsIgnoreCase("Bil")) {
                    result.add(s);
                }
            }
            return  result;
        };

        Students s1 = new Students(1, "Bilal Khan");
        Students s2 = new Students(2, "Bil Khan");
        Students s3 = new Students(4, "lal Khan");
        ArrayList<Students> o = new ArrayList<>();
        o.add(s1);
        o.add(s2);
        o.add(s3);
        System.out.println("A program that print the name of students if it is started with name of Bil ");
        System.out.println(studentsThatStartsWithBil.apply(o));


        // then Function in java
        Function <Integer , Integer> usingThen = x -> x*2;

        Function <Integer , Integer> usingThen2 = x ->  x*x*x;
        System.out.println("Using andThen() :  " +usingThen.andThen(usingThen2).apply(2));
        System.out.println("Using andThen() But different way : "+usingThen2.andThen(usingThen).apply(2));

        // compose is the reverse performing in java
        System.out.println("Using compose() same as reversing andThen() : " + usingThen.compose(usingThen2).apply(2));

        // identity function is a function that returns what you type
        Function <Object, Object > f = Function.identity();
        System.out.println("Using identity() : " + f.apply(3f + 4f));
    }

private static class Students{
        private int id;
        private String name;
        public Students(int id , String name){
            this.id = id;
            this.name = name;
        }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }
    @Override
    public String toString(){
            return this.id + " " + this.name;
    }

     }
}
