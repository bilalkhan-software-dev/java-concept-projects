package CoreJava.Multithreading;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;


public class readWriteLock {
        private  int count = 0 ;
        private final ReadWriteLock lock = new ReentrantReadWriteLock();
        private final Lock readLock = lock.readLock();
        private final Lock writeLock = lock.writeLock();

        public void increment(){
            writeLock.lock();
            try {
                    Thread.sleep(500);
                count++;
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            } finally {
                writeLock.unlock();
            }
        }

        public int getCount (){
            readLock.lock();
            try {
                return this.count;
            }finally {
                readLock.unlock();
            }
        }

    public static void main(String[] args) {

            readWriteLock lo = new readWriteLock();

            Runnable readTask  = new Runnable() {
                @Override
                public void run() {
                    for (int i=0 ;i<5; i++){
                        System.out.println(Thread.currentThread().getName() + " ->  Read the : " + lo.getCount());
                    }
                }
            };

            Runnable writeTask = new Runnable() {
                @Override
                public void run() {
                    for (int i=0 ;i<5; i++){
                        lo.increment();
                        System.out.println(Thread.currentThread().getName() + " --  incremented " );
                    }
                }
            };

            Thread writerThread  = new Thread(writeTask);
            Thread readerThread = new Thread(readTask);
            Thread readerThread2 = new Thread(readTask);

            writerThread.start();
            readerThread.start();
            readerThread2.start();

            try {
                writerThread.join();
                readerThread.join();
                readerThread2.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

        System.out.println("Final Count  : " + lo.getCount() );
    }
}
