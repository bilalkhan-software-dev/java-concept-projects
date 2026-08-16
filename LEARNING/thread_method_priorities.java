package LEARNING;

class prioThread extends Thread{
    @Override
    public void run() {
        int i=0;
        while (i<10){
            System.out.println("I am thread priorities ");
            i++;
        }
    }
}
class prioThread2 extends Thread{
    @Override
    public void run() {
        int i=0;
        while (i<10){
            System.out.println("I am thread2 priorities ");
            try {
                Thread.sleep(10000);
                 // .sleep() method for running Thread
                //  class after required time
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            i++;
        }
    }
}
class prMethod extends Thread{
      prMethod(String name){
          super(name);
         System.out.println(getName());
     }
    @Override
    public void run() {
          int i=0;
          while (i<10) {
              System.out.println("My family trees  " + this.getName());
          i++;
          }
    }
}
public class thread_method_priorities {
    public static void main(String[] args) {
//         Thread Method
/* *        prioThread t5  =  new prioThread();
        prioThread2 t6  =  new prioThread2();
        t5.start();   // Join method for running after t5 object
        try{
            t5.join();
        }
        catch (Exception e){
            System.out.println(e);
        }
        t6.start();
* */

//        Thread priorities
        prMethod r = new prMethod("Our cast is Khan ");
        prMethod r1 = new prMethod("Bilal ");
        prMethod r2 = new prMethod("Aslam Bin");
        prMethod r3 = new prMethod("Ahmad Bin");
        r3.setPriority(Thread.MAX_PRIORITY);
        r.setPriority(Thread.MIN_PRIORITY);
        r1.setPriority(Thread.MIN_PRIORITY);
//        r2.setPriority(Thread.NORM_PRIORITY);
        r.start();
        r1.start();
        r2.start();
        r3.start();


    }
}
