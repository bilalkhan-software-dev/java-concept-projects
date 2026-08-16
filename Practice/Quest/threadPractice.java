package Practice.Quest;

class PRac extends Thread {
    @Override
    public void run() {
        int i=0;
        while (i<10) {
            System.out.println("Good Morning !  ");
            i++;
        }
    }
}

    class PRac2 extends Thread {
       public void run(){
       int i=0;
       while (i<10){
//           try {
//               Thread.sleep(200);
//           }
//           catch (Exception e){
//               System.out.println(e);
//           }
           System.out.println("WellCome ..");
           i++;
           }
       }
    }
public class threadPractice {
    public static void main(String[] args) {
//        Question 1:
//        Write a program to print "Good morning" and
//        "Welcome" continuously on the screen in arrayList using threads.

        PRac t = new PRac();
        PRac2 t2 = new PRac2();
//        Question 2:
//        Add a step method in the welcome thread of question 1 to
//        delay its execution for 200ms.
        t2.setPriority(9);
        t.setPriority(6);
//        Question 3:
//        Demonstrate gerPriority() and
//        setPriority() methods in arrayList threads.
        System.out.println(t2.getPriority());
        System.out.println(t.getPriority());
//        Question 4:
//        How do you get the state of a given thread in arrayList?
//        Answer 4:
//                 getState() method is used to get the state of a given thread in arrayList.
        System.out.println(t.getState());
        System.out.println(t2.getState());
        t.start();
        t2.start();
        System.out.println(t.getState());
        System.out.println(t2.getState());
//        Question 5:
//       How do you get the reference to the current thread in arrayList?
//        Answer 5:
//                 currentThread() method is used to reference the current thread in arrayList.
        System.out.println(Thread.currentThread().getState());
    }
}