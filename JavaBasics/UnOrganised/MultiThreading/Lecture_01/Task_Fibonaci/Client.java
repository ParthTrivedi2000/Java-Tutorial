package org.allTopics.Lecture_01.Task_Fibonaci;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Client {
    public static void main(String[] args) {
        // Task:- task is to write fibonaci series via Threading.
        int input = 5;

        // Creating threadpool
        ExecutorService fibonacciExecutorService = Executors.newCachedThreadPool();
        // Since for the optimisation purpose, i want to use the same threadpool for assigning new task in each recursive
        // call to calculate the fibinacci. But issue was since to assign some task to thread I need to have that
        // executor service with me ryt. So we need to pass above created executor service (can think as threadpool as well)
        // to the fibonacci class constructor to use it in each rec call.

        Future<Integer> futureAns = fibonacciExecutorService.submit(new Fibonaci(3, fibonacciExecutorService));

        try {
            int ans = futureAns.get();
            System.out.println(ans);
        }catch (Exception e){
            System.out.println("Didn't receive value yet");
        }

    }
}
