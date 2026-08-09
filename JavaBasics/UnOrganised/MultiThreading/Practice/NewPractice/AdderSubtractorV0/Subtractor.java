package org.allTopics.Practice.NewPractice.AdderSubtractorV0;

public class Subtractor implements Runnable {

    private Count count;

    Subtractor(Count count) {this.count = count;}

    @Override
    public void run() {
        for(int i=0;i<10;i++) {
            count.decrement();
            System.out.println("Thread : " + Thread.currentThread().getName() + " is updating value to: " + count.getCnt());
        }
    }
}
