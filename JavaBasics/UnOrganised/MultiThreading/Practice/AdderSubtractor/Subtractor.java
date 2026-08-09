package org.allTopics.Practice.AdderSubtractor;

import java.util.Random;

public class Subtractor implements Runnable {
    Count cnt;
    Subtractor(Count cnt){
        this.cnt = cnt;
    }

    @Override
    public void run(){
        Random rand = new Random();
        for(int i=0;i<100;i++){
            cnt.value = cnt.value-1;
//            System.out.println("From thread "+ Thread.currentThread().getName() + " Value is " + cnt.value);
//            Thread.yield();
//            try {
//                Thread.sleep(rand.nextInt(10));  // Random sleep to introduce delay
//            } catch (InterruptedException e) {
//                e.printStackTrace();
//            }
        }
    }
}
