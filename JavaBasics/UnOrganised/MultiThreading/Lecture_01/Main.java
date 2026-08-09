package org.allTopics.Lecture_01;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // Create thread;
        // Create object of task
        // attach task object to thread

        /*
        // Task1:-
        Runnable task1 = new SumNumbers();
        System.out.println("Main Thread is: " + Thread.currentThread().getName());
        Thread t1 = new Thread(task1);
        t1.start();
        // If I manually call the sum method from here ie.e main thread then
        System.out.println("I am output of :" + Thread.currentThread().getName()+ ". And op is " + new SumNumbers().sum(100));

         */


        /*
        // Task - 2:-
        // Task is what?
        // - Task is to take number n as input and print it in the separate thread
        for(int i=0;i<100;i++){
            Runnable task = new NumberInSeperateThreads(i);
            Thread t = new Thread(task);
            t.start();
        }

         */


        // in above task we have seen, like actually we don't require to create 100 or 1000 of threads since it's wasting  CPU
        // resources bec once number will be printed all will sit ideal, so instead we can have concept of Threadpool which
        // can provides certain threads, and threadpool also maintains the Task Queue (for task. means each task will be added
        // to the queue) and whenever out of for example 5 threads we configured, so whenever out of 5 any thread becomes free
        // it will pick task from queue and start executing tasks.
        // 2 types of threadpool
        // 1) fixed 2) cached

        // Creation of Threadpool
        ExecutorService executorService = Executors.newFixedThreadPool(5);
        // So this is we have just only created threadpool, but we also need to allocate the task to them means threads are
        // ready but we have to tell them ki ye sare tasks perform krne h tum 5 ko milke aesa.

        // So here in ExecutorService, we are having execute() method similar as run() method for any thread. we need to pass the
        // task of type runnable to this method. (But also remember, this execute() method only if you implemented Runnable, if
        // you have implemented Callable, there is a method called submit().)
        for(int i=0;i<100;i++){
            Runnable task = new NumberInSeperateThreads(i);
            executorService.execute(task);
        }
    }
}