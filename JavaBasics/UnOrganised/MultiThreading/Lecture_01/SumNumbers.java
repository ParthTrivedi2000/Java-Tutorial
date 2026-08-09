package org.allTopics.Lecture_01;

public class SumNumbers implements Runnable{

    public int sum(int n){
        return n*(n+1)/2;
    }


    @Override
    public void run() {
//        System.out.println("Current Thread is: " + Thread.currentThread().getName());
        int ans = sum(100);
        System.out.println(ans);
        System.out.println("I am output of :" + Thread.currentThread().getName()+ ". And op is " + ans);
    }
}
