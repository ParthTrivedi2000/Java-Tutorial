package org.allTopics.Practice.AdderSubtractor;

public class Client {

    public static void main(String[] args) throws InterruptedException {
        Count cnt = new Count();
        System.out.println(cnt.value);
        Adder ad = new Adder(cnt);
        Subtractor sub = new Subtractor(cnt);

        Thread t1 = new Thread(ad);
        Thread t2 = new Thread(sub);
        t1.start();
        t2.start();
        // Thread.sleep(1000);
        t1.join();
        t2.join();
        System.out.println(cnt.value);
    }
}
