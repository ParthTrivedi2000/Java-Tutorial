package org.allTopics.Lecture_04;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

public class WebScraper implements Callable<Void> {
    String[] urls;
    ExecutorService es;
    WebScraper(String[] urls, ExecutorService es){
        this.urls = urls;
        this.es = es;
    }

    @Override
    public Void call() throws Exception {
        for(int i=0;i<urls.length;i++){
            int finalI = i;
            Future<Void> futurePrint = (Future<Void>) es.submit(()->{
                System.out.println("Scrapping for "+ finalI + "th url");

                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }


            });
        }
        return null;
    }
}
