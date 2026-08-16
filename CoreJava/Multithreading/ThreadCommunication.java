package CoreJava.Multithreading;

class SharedResources {
    private int data;
    private boolean hasData ;


    public  synchronized void produce (int value ){
            while (hasData){
                try {
                    wait();
                }catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        data = value;
        System.out.println(Thread.currentThread().getName() + " Produced : " + value );
        hasData = true ;
        notify();
    }

    public synchronized int  consume (){
            while (!hasData) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
            hasData = false;
        System.out.println(Thread.currentThread().getName()  + " Consumed : " + data);
            notify();
            return  data;
    }
}
class Consumer implements Runnable{

    private SharedResources sharedResources ;
    Consumer(SharedResources sharedResources){
        this.sharedResources = sharedResources;
    }
    @Override
    public void run() {
        for (int i=1; i<=5; i++){
                this.sharedResources.consume();
        }
    }
}

class Producer implements Runnable{
    private SharedResources resources ;

    Producer(SharedResources resources){
        this.resources = resources ;
    }

    @Override
    public void run() {
        for (int i=1; i<=5;i++){
            this.resources.produce(i);
        }
    }
}
public class ThreadCommunication {
    public static void main(String[] args) {

        SharedResources  re = new SharedResources();
        Thread t1 = new Thread(new Producer(re ));
        Thread t2 = new Thread(new Consumer(re));
        t1.start();
        t2.start();

    }
}
