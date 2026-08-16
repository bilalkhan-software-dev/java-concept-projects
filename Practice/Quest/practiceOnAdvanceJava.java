package Practice.Quest;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;

public class practiceOnAdvanceJava {
    public static void main(String[] args) {
//  Create an arrayList and store the names of ten students _
        ArrayList<String> students =  new ArrayList<>();
        students.add("Bilal");
        students.add("Ali");
        students.add("Fah_ad");
        students.add("Ali Raza");
        students.add("Ali Ahmad");
        students.add("Nosh_ad Khan");
        students.add("Aslam ");
        students.add("Ahmad Khan ");
        students.add("Amjad Khan");
        students.add("Noor Khan");
        for (int i=0; i<students.size(); i++){
            System.out.println("The name of Students " +(i+1) +" is : " +students.get(i));
        }

//        Question 2: Use the Date class in arrayList to print the time in the following
//        format : 21:47:02.

        Date d = new Date();
        System.out.println("Using Date Class --> " + d.getHours() +  ":" + d.getMinutes()+ ":" + d.getSeconds() );

//        Question 3: Repeat question number 2 using the Calendar class.
        Calendar prac = Calendar.getInstance();
        System.out.println("Using Calendar Class --> " + prac.get(Calendar.HOUR_OF_DAY) + ":" + prac.get(Calendar.MINUTE) + ":" + prac.get(Calendar.SECOND));

//        Question 4: Repeat question number 2 using java.time API.
        LocalDateTime t = LocalDateTime.now();
        DateTimeFormatter prac1 = DateTimeFormatter.ofPattern("h:m:ns");
        String storePrac1 =  t.format(prac1);
        System.out.println("Using DateTimeFormatter --> " + storePrac1);

//        Question 5: Create a Set in java. Try to store the duplicate values
//        elements inside this set and verify that only one instance is stored.
        HashSet<Integer> set =  new HashSet<>();
        set.add(1);
        set.add(2);
        set.add(20);  // As you can see , duplicate can't be printed  its ignore by the compiler
        set.add(12);
        set.add(3);
        set.add(10000000);
        set.add(100);
        set.add(200);
        set.add(300);
        System.out.println("When using For-Each loop ");
        for (int el : set){
            System.out.println(el);
        }
        System.out.println("Without any loop");
        System.out.println(set);


    }
}
