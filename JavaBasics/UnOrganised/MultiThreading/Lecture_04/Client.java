package org.allTopics.Lecture_04;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Client {
    public static void main(String[] args) throws ExecutionException, InterruptedException {

        // creating fixed size threadpool
        ExecutorService es = Executors.newFixedThreadPool(10);

        String[] urls = {"http://example.com/page1"
                , "http://example.com.page2"
                , "http://example.com.page3"
                , "http://example.com.page4"
                , "http://example.com.page5"
        };

        // create task ans pass it to es.submit() method which will return future object
        Future<Void> futureAns = es.submit(new WebScraper(urls,es));
        System.out.println(futureAns.get());
    }
}
