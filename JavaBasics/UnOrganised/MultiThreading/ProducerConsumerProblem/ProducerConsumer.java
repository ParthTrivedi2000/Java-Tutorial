package org.allTopics.ProducerConsumerProblem;

import java.util.LinkedList;
import java.util.Queue;

public class ProducerConsumer {
    public static void main(String[] args) {
        // As soon as program start, we want 2 threads to be started. 1 which calls the produce() & other for
        // consumer which call the consume()

        // 1st creating the object of this current class from which we are creating 2 threads.
        ProducerConsumer pc = new ProducerConsumer();

        // Now need 2 threads
        Thread producerThread = new Thread(
                /*This is Runnable object. We have to provide the impl of Run --> which calls the produce
                * method from this new producer thread*/
                ()->{
                    try {
                        pc.produce();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
                , "ProducerThread");

        Thread consumerThread = new Thread(() -> {
            try {
                pc.consume();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }, "ConsumerThread");

        producerThread.start();
        consumerThread.start();

        System.out.println("Program finished.");


    }

    // Now for producer consumer --> we have the Queue which behaves as store (we can simply take single int
    // variable as well. And another is capacity variable. (just move this variables at top, I have just keep
    // it here to remember the flow in which I should write the Producer-Consumer problem).
    private Queue<Integer> queue = new LinkedList<Integer>();
    private final int CAPACITY = 5;


    private void produce() throws InterruptedException {
        int value=0;
        // see this method is producing continously i.e. infinite time. So we need infinite loop 1st.
        while(true){
            // now here we have to synchronize the current thread with other thread. So we will use the
            // synchronize block and mainly we will use the (this) i.e. calling object inside it, so that
            // lock will be applied on it.
            synchronized (this) {
                // Now main 2 purpose of producer
                // - till store (i.e. queue) is full, I should wait.
                // - once there is any space in it, I can produce it. but as soon as I produce, I should notify
                // the consumer thread as well.
                while(queue.size() >= CAPACITY){
                    System.out.println("Store is full. So Waiting for someone to consume...");
                    this.wait();
                }
                // else we can generate the value
                System.out.println(Thread.currentThread().getName()+" producing item - "+value);
                queue.add(value);
                value++;
                this.notifyAll();
                System.out.println(Thread.currentThread().getName()+" notified all the consumers");
            }

            // Simulating that this much time took for producing an item.
            Thread.sleep(1000);
        }
    }

    public void consume() throws InterruptedException {
        while(true){
            synchronized (this) {
                while(queue.size() == 0){
                    this.wait();
                }
                System.out.println(Thread.currentThread().getName()+" consuming item - "+queue.poll());
                this.notifyAll();
                System.out.println(Thread.currentThread().getName()+" notified all the producers");
            }
            Thread.sleep(2000);
        }
    }
}
