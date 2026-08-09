package org.allTopics.Lecture_01.Task_Factorial;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

public class FactorialCal implements Callable<Integer> {
    private int input;
    private ExecutorService executorService;

    FactorialCal(int n, ExecutorService executorService){
        this.input = n;
        this.executorService = executorService;
    }

    @Override
    public Integer call() throws Exception {
        if(input<=2) return input;
        System.out.println("From Thread " + Thread.currentThread().getName() + " calculated fact for " + input);
        Thread.currentThread().join(2000);
        Future<Integer> futureAns =  executorService.submit(new FactorialCal(input-1,executorService));

        return input * futureAns.get();
    }
}
