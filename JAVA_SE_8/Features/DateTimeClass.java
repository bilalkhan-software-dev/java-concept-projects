package JAVA_SE_8.Features;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.TimeZone;


public class DateTimeClass {
    public static void main(String[] args) {
//         System.currentTimeMillis()  Print date in java using this
//        System.out.println("This is the year where java has been created after 1971 o" +
//                "f 1 jan : " + System.currentTimeMillis()/1000/3600/24/365);

//        long value
//        System.out.println(Long.MAX_VALUE);
//        System.out.println(System.currentTimeMillis());


//        Calendar class
        Calendar c = Calendar.getInstance();
        System.out.println(c.getTime());
        System.out.println(c.getTimeZone().getID());
        System.out.println(c.getCalendarType());
//        Implementing calendar method using .get
        System.out.println(c.get(Calendar.DATE));
        System.out.println(c.get(Calendar.MINUTE));
        System.out.println(c.get(Calendar.SECOND));
        System.out.println(c.get(Calendar.YEAR));
        System.out.println("This is time in Pakistan \n" + c.get(Calendar.HOUR_OF_DAY) + ":" + c.get(Calendar.DATE)  + ":" + c.get(Calendar.YEAR) );

//        Gregorian Calendar
        GregorianCalendar f = new GregorianCalendar();
        System.out.println("Gregorian Calendar");
        System.out.println(f.isLeapYear(2024));
        for (int i=0 ; i<631; i++) {
            System.out.println(TimeZone.getAvailableIDs()[i]);
            if (TimeZone.getAvailableIDs()[i].equalsIgnoreCase("Asia/Karachi")) {
                System.out.println("We found Pakistan");
                break;
            }
        }
            System.out.println("This is total length of time zone : " + TimeZone.getAvailableIDs().length);
            System.out.println(TimeZone.getAvailableIDs()[14]);
            System.out.println(TimeZone.getAvailableIDs()[14]);
            System.out.println(TimeZone.getAvailableIDs()[24]);
            System.out.println(TimeZone.getAvailableIDs()[34]);
            System.out.println(TimeZone.getAvailableIDs()[610]);
        }
    }
