package org.allTopics.ExecutorFramework;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Main {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        // factorial

        // create factorial class --> implements the callable
        ExecutorService es = Executors.newCachedThreadPool();
        Factorial fact = new Factorial(5,es);
        Future<Integer> finalAnsFuture = es.submit(fact);
        int ans = finalAnsFuture.get();
        System.out.println(ans);
    }

}
