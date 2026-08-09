package org.allTopics.Lecture_01;

public class NumberInSeperateThreads implements Runnable{
    int num;
    NumberInSeperateThreads(int num){
        this.num = num;
    }

    public void funct(int n){
        System.out.println(n);
    }

    @Override
    public void run() {
        funct(num);
    }
}
