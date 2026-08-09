package org.allTopics.Practice.NewPractice.AdderSubtractorV1;

import java.util.concurrent.locks.Lock;

public class Subtractor implements Runnable {

    private Count count;
    private Lock lock;

    Subtractor(Count count, Lock lock) {
        this.count = count;
        this.lock = lock;
    }

    @Override
    public void run() {
        for(int i=0;i<10;i++) {
            lock.lock();
            count.decrement();
            lock.unlock();
            System.out.println("Thread : " + Thread.currentThread().getName() + " is updating value to: " + count.getCnt());
        }
    }
}
