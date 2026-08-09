package org.allTopics.EngineeringDigest;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Th03UnfairLockExample {

    private final Lock unfairLock = new ReentrantLock();

    public void accessResource(){
        unfairLock.lock();
        try{
            System.out.println(Thread.currentThread().getName() + " acquired the lock");
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        }
        finally {
            System.out.println(Thread.currentThread().getName() + " released the lock");
            unfairLock.unlock();
        }
//        System.out.println("accessResource");
    }

    public static void main(String[] args) {
        Th03UnfairLockExample example = new Th03UnfairLockExample();

        Runnable runnable = new Runnable() {
            public void run() {
                example.accessResource();
            }
        };

        Thread thread1 = new Thread(runnable, "Thread-1");
        Thread thread2 = new Thread(runnable, "Thread-2");
        Thread thread3 = new Thread(runnable, "Thread-3");

        thread1.start();
        thread2.start();
        thread3.start();


    }
}

/*
If you run above program, it will give output in different order everytime. means sometimes thread1 ,2,3, sometimes
thread2,3,1 etc etc... So there are 2 things over here, 1st is in which turn threads are scheduled and in which turn
threads have requested for locks.

- so in above case there is unfairness of locks is there, i.e. aesa nh h ki jisne pehle request kiya tha usko pehle
milega, instead suppose 3 threads reached and requested for lock so currently lock is assigned to any of them randomly
which is unfair ryt.
- To make it fair, you can just pass the true in the bracket while initializing the lock, then you can have the fairness
of the lock. it means 3 threads have requested then jo bhi pehle request kiya hoga usko pehle milega lock.
private final Lock unfairLock = new ReentrantLock(true);

- Now another thing is ki now if you think ki after making fair lock in above example if we run then code should
print in the same order as thread-1,2,3 then something is missing in understanding. see as we discussed above,
there are 2 things. means scheduling of threads, requesting of locks by threads. So in above program once we wrote
thread1.start(), thread2.start(), thread3.start() --> it is upto the Thread scheduler like how it is scheduling the
threads on basis of thread priority and so many factors are there. So I just mean to say ki after writing above line
in above sequence, it does not mean ki it will be scheduled in the same sequence, that's why we can't expect them
in same order sequence. But if we want exact same sequence then we can write like
thread1.start();
thread1.sleep(50);
thread2.start();
thread2.sleep(50);
thread3.start();

Please understand well like what we did, means when we instantiated thread, then we wrote sleep(50) i.e. here during
that 50 milisecond thread will be already from NEW state to RUNNABLE state, and hence it will make request for lock
1st always. And then 2nd thread is started and we waited for 50 ms, so in the meantime it was also scheduled by
thread scheduler and then it is acquiring the lock and then 3rd thread is acquiring.
But actually it is not required ryt, means we don't want to make wait for 50 ms.



- Now just think suppose there are 20 threads/100 threads. And those 100 are requesting for lock. now if lock is not
created as fair, then as we know it will be actually assigned totally randomly. So it might happen for example
20 numbered thread never get time to get lock, and it keeps on waiting for lock. So this is known as starvation
of thread bec thread is waiting but not getting resource.
So to prevent it we will be having fairness of lock, in which locks were assigned in FIFO manner only between the
requested threads.


Disadvantage of Synchronized :- or why we use locks over synchronized
1) Fairness is not there.(in synchronized, whatever locks it is implementing internally, it does not have fairness)
2) Blocking is always indefinite. (means abhi hmne kese check kiya tha ki we can have option to choose of waiting for
few mins like using trylock(), waiting for 3-4 secs then thread won't wait for lock etc etc...i mean this all things
won't possible in synchronized, it will be default keeps on waiting for indefinite time till the moment lock is available).
3) Interuptability is not available.:- means using locks() explicitly hmare pass wo advantage rehta h ki suppose koi
interuption pe lock ko me release krdu & can assign to interrupted thread since it is high priority as it requires
urgently. But this is not possible if we are using synchronized.
4) Read/Write Locking not possible in synchronized. bec it doesn't identifies between read or write. But it can possible
by using 2 locks explicitly. (which is our next & last topic).
(Please check the ReadWriteCounter example)





 */
