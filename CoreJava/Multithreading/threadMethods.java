package CoreJava.Multithreading;

class thread extends Thread {

    thread(String name) {
        super(name);
    }

    @java.lang.Override
    public void run() {
        System.out.println("RUNNING");
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}




public class threadMethods   {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("======    Thread State ======");
        thread t1 = new thread("T-1");
        System.out.println(t1.getState());
        t1.start();
        System.out.println(t1.getState());
        Thread.sleep(100);
        System.out.println(t1.getState());
        t1.join();
        System.out.println(t1.getState());



    }
}
