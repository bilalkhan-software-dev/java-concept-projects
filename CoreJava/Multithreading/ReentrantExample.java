package CoreJava.Multithreading;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

class ex {

    private final Lock lc = new ReentrantLock();

    public void outer() {
        lc.lock();
        try {
            System.out.println("Outer Method ");
            inner();
        } finally {
            lc.unlock();
        }
    }

    public void inner() {
        lc.lock();
        try {
            System.out.println("Inner Method");
        } finally {
            lc.unlock();
        }
    }
}


public class ReentrantExample {
    public static void main(String[] args) {
       ex ample = new ex() ;
       ample.outer();

    }
}
