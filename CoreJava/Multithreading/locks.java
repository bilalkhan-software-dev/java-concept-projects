package CoreJava.Multithreading;


import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

class BankAccount {
    private int balance = 100;
    private final Lock lock = new ReentrantLock();

    public void withdraw(int amount) {
        System.out.println(Thread.currentThread().getName() + " attempting to withdraw " + amount);
        try {
            if (lock.tryLock(1000, TimeUnit.MILLISECONDS)) {
                if (balance >= amount) {
                    try {
                        System.out.println(Thread.currentThread().getName() + " proceeding with withdrawal");
                        Thread.sleep(10000); // Simulate time taken to process the withdrawal
                        balance -= amount;
                        System.out.println(Thread.currentThread().getName() + " completed withdrawal. Remaining balance: " + balance);
                    } catch (Exception e) {
                        Thread.currentThread().interrupt();
                    } finally {
                        lock.unlock();
                    }
                } else {
                    System.out.println(Thread.currentThread().getName() + " insufficient balance");
                }
            } else {
                System.out.println(Thread.currentThread().getName() + " could not acquire the lock, will try later");
            }
        } catch (Exception e) {
            Thread.currentThread().interrupt();
        }
    }
}



public class locks {
    public static void main(String[] args) {
        BankAccount HBL = new BankAccount();

        Runnable r = new Runnable() {
            @Override
            public void run() {
                    HBL.withdraw(50);
            }
        } ;


        Thread t1 = new Thread(r, "Thread-1");
        Thread t2 = new Thread(r, "Thread-2") ;

               t1.start();
               t2.start();
        try {
                    t1.join();
                    t2.join();
        } catch (Exception e) {
           e.printStackTrace();
        }
    }
}
