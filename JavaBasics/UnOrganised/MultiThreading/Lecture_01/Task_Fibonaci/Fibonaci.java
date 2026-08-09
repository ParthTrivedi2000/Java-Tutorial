package org.allTopics.Lecture_01.Task_Fibonaci;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

public class Fibonaci implements Callable<Integer> {
    int num;
    ExecutorService executorService;
    Fibonaci(int num, ExecutorService executorService){
        this.num = num;
        this.executorService = executorService;
    }

//    int fibExec(){
//        if(num<=0) return num;
//        return(num-1) + (num-2);
//    }

    @Override
    public Integer call() throws Exception {
        System.out.println("Calculating "+num+" th number using Thread :- "+ Thread.currentThread().getName());
        if(num<=1) return num;

        Future<Integer> futureFirst =  executorService.submit(new Fibonaci(num-1,executorService)); // this will return promise
        Future<Integer> futureSecond =  executorService.submit(new Fibonaci(num-2,executorService));

        // Since we got the promise, but we haven't resolved or get the values from it.
        // So 1st we need to get the values from it.
        int x = futureFirst.get();
        int y = futureSecond.get();

        return x+y;
    }
}
