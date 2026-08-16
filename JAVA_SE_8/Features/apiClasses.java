package JAVA_SE_8.Features;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

public class apiClasses {
    public static void main(String[] args) {
//        LocalDate Class
        LocalDate date = LocalDate.now();
        System.out.println("Using LocalDate : " + date);
        System.out.println();


//        LocalTime Class
        LocalTime time = LocalTime.now();
        System.out.println("Using LocalTime : " + time);
        System.out.println();


//        LocalDateTime Classes
        LocalDateTime dateTime = LocalDateTime.now();
//        this is accurate and consistent because values are present in nanoseconds
        System.out.println("Using  LocalDateTime  " + dateTime);
        System.out.println();


//        Gregorian Calendar Class
        GregorianCalendar l = new GregorianCalendar();
        System.out.println("Using Gregorian Calendar ");
        System.out.println(l.getTimeZone().getDisplayName());
        System.out.println();



//        Calendar Abstract Class
        Calendar c = Calendar.getInstance();
        System.out.println("Using Calendar Abstract Class with static method .getInstance method");
        System.out.println(c.getTimeZone().getID());
        System.out.println(c.getTime());
        System.out.println();


//        Date Class
        Date f = new Date();
        System.out.println("Using Date Class : "  + f);


//        DateTimeFormatter
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/M/yyyy , E | h:m:s a");
        DateTimeFormatter dtf2 = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

        String myDt = dateTime.format(dtf);
        System.out.println(myDt);

        String m = dateTime.format(dtf2);
        System.out.println(m);

    }
}
