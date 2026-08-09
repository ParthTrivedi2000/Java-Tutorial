package org.allTopics.EngineeringDigest;

class SharedResource {
    private int data;
    private boolean hasData;

    public synchronized void produce(int value){
        while(hasData){
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException(e);
            }
        }
        data = value;
        System.out.println("Producing data: " + data);
        hasData = true;
        notify();
    }

    public synchronized int consume(){
        while(!hasData){
            try{
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException(e);
            }
        }
        System.out.println("Consuming data: " + data);
        hasData = false;
        notify();
        return data;
    }
}

class Producer implements Runnable {
    private final SharedResource sharedResource;
    public Producer(SharedResource sharedResource) {
        this.sharedResource = sharedResource;
    }
    public void run() {
        for (int i = 0; i < 10; i++) {
            sharedResource.produce(i);
        }
    }
}

class Consumer implements Runnable {
    private final SharedResource sharedResource;
    public Consumer(SharedResource sharedResource) {
        this.sharedResource = sharedResource;
    }
    public void run() {
        for (int i = 0; i < 10; i++) {
            sharedResource.consume();
        }
    }
}

class ThreadCommunication {
    public static void main(String[] args) {
        SharedResource sharedResource = new SharedResource();
        Thread producerThread = new Thread(new Producer(sharedResource));
        Thread consumerThread = new Thread(new Consumer(sharedResource));
        producerThread.start();
        consumerThread.start();
        try {
            producerThread.join();
            consumerThread.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("main ended");

        // If you are having multiple consumers, then you can use notifyAll() method to notify all the consumers.
    }
}

/*
Thread Safety :-
- we heard lots of times like this thing is thread safe, this thing is not thread safe etc etc...but
what actually we mean by Thread safe?

- So thread safe means simly if any object or code block in java, if multiple threads are accessing that
object/ code block, the there is a guarantee that there will be no unexpected results and no race condition
occurs, this is known as thread safe.

- The Object or Code block in Java is called Thread Safe when it provides guarantees that there will be no
Unexpected result and no Race condition and no data corruption if multiple threads are trying to access that
object/code block.

- So even whatever we have seen above till now like synchronized methods, keyword, reenterant locks, readwrite lock,
producer consumer wait, notify methods, all those things are example of making some block of code/object to Thread
Safe.

 */