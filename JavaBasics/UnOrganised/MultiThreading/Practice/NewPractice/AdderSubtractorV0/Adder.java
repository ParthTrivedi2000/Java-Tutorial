package org.allTopics.Practice.NewPractice.AdderSubtractorV0;

public class Adder implements Runnable {
    private Count count;

    Adder(Count count) {this.count = count;}

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            count.increment();
            System.out.println("Thread : " + Thread.currentThread().getName() + " is updating value to: " + count.getCnt());
        }
    }

}
