package LEARNING;

class basicThread extends Thread{
    @Override
    public void run(){
        int i = 0;
        while (i<30) {
            System.out.println("The counting is started .....");
            i++;
        }
    }
}
class basicThread2 extends Thread{
    @Override
    public void run(){
        int i = 0 ;
        while (i<30) {
            System.out.println("The counting is tired after so much running  .....");
            i++;
        }
    }
}

class implThread implements Runnable{
    @Override
    public void run() {
        for (int i=0; i<50; i++){
            System.out.println("Thread using implements with keyword Runnable is  running .....");
        }
    }
}class implThread2 implements Runnable{
    @Override
    public void run() {
        for (int i=0; i<50; i++){
            System.out.println("Thread2 using implements is  running .....");
        }
    }
}

class th extends Thread{
    th(String name){
        super(name);
    }
    public void run(){
        int i;
        for (i=0;i<3;i++){
            System.out.println("Hello I am constructor of Thread using extend ..."+ this.getName());
//            System.out.println("The name of thread is :" + this.getName());
        }


    }
}

class tt implements Runnable {
    tt(String name , String location ) {
        super();
    }
    public void run(){
        for (int i=0;i<3;i++){
            System.out.println("Hello I am constructor of Thread using implement ...");
        }
    }
}
public class thread {
    public static void main(String[] args) {
/* *         Thread using extend class --> KEYWORD  " Thread "  * */
//        basicThread t = new basicThread();
//        basicThread2 t2 = new basicThread2();
//        t.start();
//        t2.start();

//     Thread in java using  implement class  --> KEYWORD " Runnable "
        /* *
        Thread t4 = new Thread(new implThread());
        Thread t5 = new Thread(new implThread2());
        t4.start();
        t5.start();

        * */

//        Constructor in Thread using extend class
/*
        th t6 =new th("Bilal Khan");
        th t7 = new th("Aslam Khan ");
        t6.start();
        t7.start();
        System.out.println("The id of thread is : " + t6.getName()); // this is not available in this update
        System.out.println("The name of thread is " + t7.getName());
*/


        //        Constructor in Thread using implement  class
        Thread t8 = new Thread(new tt("Bilal Khan", "Gujranwala"));
        t8.start();
        System.out.println("The name of thread is : " + t8.getName());
    }
}
