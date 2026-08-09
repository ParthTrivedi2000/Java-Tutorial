package org.allTopics.EngineeringDigest;

/*
So what happens is, in Read-Write Lock, synchronized keyword can not identify between read and write locks
means if any no. of threads want read lock then why to block them unnecessarily since they are only asking for read
lock. If multiple threads need write lock then we can assign only 1 at a time.

So this thing, identification between read/write lock can't possible in the synchronized keyword, but it's possible
by using explicit locks.

- ReadWriteLock allows multiple threads to read resources concurrently as long as no thread is writing to it.
It ensures exclusive access for write operations.

More Understanding about ReadWriteLock:-
- So multiple threads can acquire readLock simultaneously. How amazing !! previously threads needs to wait even though
it only wants to read still, but now they don't need to wait, they can access resource if they want to read only.

- But most important thing is, any thread can acquire readLock only when writeLock is not acquired by anyone. means
if writeLock is already acquired by some other thread, then once it releases write lock then only other threads can
acquire read lock.

 */

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class Th04ReadWriteLockCounter {

    private int count = 0;
    private final ReadWriteLock lock = new ReentrantReadWriteLock();
    private final Lock readLock = lock.readLock();
    private final Lock writeLock = lock.writeLock();

    public void increment() {
        writeLock.lock();
        try{
            count++;
            Thread.sleep(50);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            writeLock.unlock();
        }
    }

    public int getCount() {
        readLock.lock();
        try{
            return count;
        }finally {
            readLock.unlock();
        }
    }


    public static void main(String[] args) {
        Th04ReadWriteLockCounter counter = new Th04ReadWriteLockCounter();

        Runnable readTask = new Runnable() {
            public void run() {
                for (int i = 0; i < 10; i++) {
                    System.out.println(Thread.currentThread().getName() + " reads: " + counter.getCount());
                }
            }
        };

        Runnable writeTask = new Runnable() {
            public void run() {
                for (int i = 0; i < 10; i++) {
                    counter.increment();
                    System.out.println(Thread.currentThread().getName() + " incremented to " + counter.getCount());
                }
            }
        };

        Thread writeThread = new Thread(writeTask, "writeThread");
        Thread readThread1 = new Thread(readTask, "readThread1");
        Thread readThread2 = new Thread(readTask, "readThread2");

        writeThread.start();
        readThread1.start();
        readThread2.start();

        try {
            writeThread.join();
            readThread1.join();
            readThread2.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println("Final Counter: " + counter.getCount());
        System.out.println("main ended");
    }
}

/*
DeadLock :-

 */
