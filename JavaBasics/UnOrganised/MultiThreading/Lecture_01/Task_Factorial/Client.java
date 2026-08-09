package org.allTopics.Lecture_01.Task_Factorial;

import java.util.concurrent.*;

public class Client {
    public static void main(String[] args) {
        Thread t1 = new Thread();

        int input = 5;

        ExecutorService factorialExecutorService = Executors.newCachedThreadPool();
        // this service needs to be passed to the Runnable/Callable task

        Future<Integer> futureAns =  factorialExecutorService.submit(new FactorialCal(input,factorialExecutorService));

        try {
            System.out.println(futureAns.get());
        } catch (InterruptedException | ExecutionException e) {
            throw new RuntimeException(e);
        }
    }
}
