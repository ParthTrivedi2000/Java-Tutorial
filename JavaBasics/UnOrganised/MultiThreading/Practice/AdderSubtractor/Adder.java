package org.allTopics.Practice.AdderSubtractor;

import java.util.Random;

public class Adder implements Runnable {
    Count cnt;
    Adder(Count cnt){
        this.cnt = cnt;
    }

    @Override
    public void run(){
        Random rand = new Random();
        for(int i=0;i<100;i++){
            cnt.value = cnt.value+1;
//            int temp = cnt.value;
//            temp = temp + 1;
//            cnt.value = temp;
//            System.out.println("From thread "+ Thread.currentThread().getName() + " Value is " + cnt.value);
//            try {
//                Thread.sleep(1000);
//            } catch (InterruptedException e) {
//                e.printStackTrace();
//            }
//            try {
//                Thread.sleep(rand.nextInt(10));  // Random sleep to introduce delay
//            } catch (InterruptedException e) {
//                e.printStackTrace();
//            }
        }
    }
}
