package org.allTopics.EngineeringDigest;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Th02ReenterantlockExample {

    private final Lock lock = new ReentrantLock();

    public void outerMethod(){
        lock.lock();
        try {
            System.out.println("from outer method");
            innerMethod();
        }
        finally {
            lock.unlock();
        }
    }

    public void innerMethod(){
        lock.lock();
        try {
            System.out.println("from inner method");
        }
        finally {
            lock.unlock();
        }
    }

    public static void main(String[] args) {
        Th02ReenterantlockExample example = new Th02ReenterantlockExample();
        Runnable runnable = new Runnable() {
            public void run() {
                example.outerMethod();
            }
        };

        Thread thread1 = new Thread(runnable, "Thread-1");
        Thread thread2 = new Thread(runnable, "Thread-2");
        thread1.start();
        thread2.start();
        System.out.println("Thread-1 started");
        System.out.println("Thread-2 started");

        try{
            thread1.join();
            thread2.join();
        }
        catch(InterruptedException e){
            e.printStackTrace();
            throw new RuntimeException(e);
        }

        System.out.println("main ended");
    }
}

/*
Please understand this carefully.
Why it is called Reenterantlock?
- See ideally what should happen in above call. as per locks knowledge we know till now, like there is 1 lock
and 1 thread can acquire it and then once it release then only next thread can acquire it correct.

- So what's happening in above example? please try to think/guess op without running above code?

- see when 1st thread is reaching to outermethod(), it acquires a lock then it printed ("outer method").
Then innermethod() is called. Now it reaches to innermethod(). Now again lock.lock() was written. So it will
try to acquire the lock. but based on our current knowledge it will be waiting for lock to release correct?
so it seems to be an deadlock situation ryt?

- But no it's not. just run the code & see the output.

- How Reenterantlock works? And why it is called reenterantlock instead of normal lock?
So from the name itself it would be self understood, reenterantlock it means it allows same acquired thread
(again note the statement correctly, not any other new thread, any other thread can't acquire same lock till
the moment lock is released) but same thread can acquire same lock / or we can say re enter the lock multiple
times.

You can understand like this, assume lock as house --> then the one who is having key of that house can use
bedroom(1st time acquiring) as well as washroom(2nd time acquiring) as well as kitchen(3rd time acquiring)
means everything inside house.

- So how reenterant lock designed? --> basically it maintains the acquires count by the thread (again note here
we are talking about same thread only, bec any another new thread can't acquire same till the moment lock
is release by current count), so suppose thread-1 has acquired lock.lock() in multiple places, then it maintains
the number of count it has acquired the locks. Once thread-1 releases the lock by lock.unlock() by that much number
of time.

- Case - 2:-
suppose in above code we have removed lock.unlock from outermethod's finally block and
inside the inner method's finally block only, we placed lock.unlock() 2 times, then also it will work fine since
thread is acquiring lock 2 times and releasing 2 times. And it will work fine. (please try to execute with this case)

- Case - 3:-
Suppose in above code we acquire 2 times lock.lock(). now we kept lock.unlock() inside outermethod() method, but
include 2 times lock.unlock() inside innermethod()'s finally block. So now try to run the code. Now you will
get the Exception since thread-1 is acquiring lock 2 times & releasing 3 times which won't possible so.

NOte:- so always remember, best practice is to acquire lock and do release inside the finally only everytime
bec that portion will run everytime without missing so.

Summary:-
So we have learnt below things:-
--> Reenterant Lock:- for locks, we explored concrete implementation reenterant lock and we explored 4 methods of it.
-  lock() :- waiting for indefinitely till the moment lock is available
- trylock() {this is without time, means just check if lock is already acquired by another thread then move ahead}
- trylock(time, timeunit) :- {wait for lock to be released within the mentioned time, else move ahead}
- unlock() :-
- lockinteruptably():- thread is waiting for previous thread to complete or till thread come to interruption.

--> also seen, how reentrancy of reenterant lock works and preventing the deadlock by maintaining the counts of
acquire & releasing locks count.

- During the above lock period, what is the state of the thread?
So thread of the state would be either RUNNING/BLOCKED/TIMED WAITING/BLOCKED WAITING based on the which thread
and which lock we were talking about.

 */