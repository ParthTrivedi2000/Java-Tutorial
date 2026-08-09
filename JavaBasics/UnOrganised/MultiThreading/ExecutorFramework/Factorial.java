package org.allTopics.ExecutorFramework;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

public class Factorial implements Callable<Integer> {
    private int n;
    ExecutorService es;
    Factorial(int n, ExecutorService es) {
        this.n = n;
        this.es = es;
    }

    @Override
    public Integer call() throws Exception {
        // need to use submit method
        if(n==0||n==1) return 1;;

        Future<Integer> futureData = es.submit(new Factorial(n-1,es));
        int smallAns = n * futureData.get();
        return smallAns;
    }
}
