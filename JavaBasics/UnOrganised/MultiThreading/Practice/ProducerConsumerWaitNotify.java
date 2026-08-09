package org.allTopics.Practice;

import java.util.LinkedList;

public class ProducerConsumerWaitNotify {

    private LinkedList<Integer> queue = new LinkedList<Integer>();
    private int capacity;

    public ProducerConsumerWaitNotify(int capacity) {
        this.capacity = capacity;
    }

    public static void main(String[] args) throws InterruptedException {
        ProducerConsumerWaitNotify pcw = new ProducerConsumerWaitNotify(10);

        Thread t1 = new Thread(new Runnable() {
            public void run() {
                try {
                    pcw.produce();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        Thread t2 = new Thread(new Runnable() {
            public void run() {
                try {
                    pcw.consume();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Program ended");
    }


    private void produce() throws InterruptedException {
        int value=0;
        while(true){
            synchronized (this){
                if(queue.size() == capacity){
                    System.out.println("Queue is full");
                    // notify the consumer before going to the wait
                    notify();
                    wait();
                }

                // if size is not full --> then we can add it to the store queue
                System.out.println("Producer is generating..."+ value);
                queue.add(value);
                notify();
            }
        }
    }

    private void consume() throws InterruptedException {
        while(true){
            synchronized (this){
                if(queue.size() == 0){
                    System.out.println("Queue is empty");
                    // notigying the producer
                    notify();
                    wait();
                }
                System.out.println("Consumer is consuming...");
                queue.removeFirst();
                notify();
            }
        }
    }


}
