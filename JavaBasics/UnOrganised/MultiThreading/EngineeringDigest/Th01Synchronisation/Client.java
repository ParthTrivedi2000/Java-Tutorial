package org.allTopics.EngineeringDigest.Th01Synchronisation;

/*
Let's learn synchronization.
- just create a class Counter
- create MyThread class. inside it inject the variable counter via constructor injection.
And then @override the run method which just increment the count variable 1000 times.
- Create the client (we are already in the client so no try to code here only)
inside it create 1 object of counter (which will be shared with multiple threads hence called as Shared Resource)
And then create 2 instance of MyThread t1 & t2. Pass the same counter object in both instance's constructor.
- Now start the threads.
- And also add the join methods for both the thread to wait their completion.
- Now add the print the value of counter. And see what it shows. Again run the program & see output, what it
shows? it will different for each time.

Why?

So single instance/object is shared across multiple threads, hence both the threads trying to access & mainly modify
same resource simultaneously & next time read it, so it is generating unpredictable output.
This situation is known as Race Condition.

The part of the code which is accessing data simultaneously or modifying data simultaneously is known as
Critical Section of code. (In above case increment() & getCount() method of Counter class is called as
Critical Section, since both threads reach there (at that method line), both are executing the code simultaneously.


How to avoid it? --> Synchronization

With the help of Synchronization, we are preventing the multiple threads to access & modify critical
section simultaneously. This is known as Mutual Exclusion applied on resource.


1) Using Synchronized method (See Counter class for solution)
2) Using Synchronized block (see Counter class for solution)

3) Locks :-
- Intrinsic Locks :- These are built into every object in Java. You don't see them, but they are there.
When you use synchronized keyword, you are using these automatic locks.
- Explicit Locks :- These are more advanced locks you can control yourself using the Lock class from
java.util.concurrent.locks. You explicitly say when to lock and when to unlock, giving you more control on
how and when thread can access/read/write/modify some resource.


When a thread invokes a synchronized method, it automatically acquires the intrinsic lock for that method's object
and releases it when the method returns. The lock release occurs even if the return was caused by an uncaught exception.

 */

public class Client {
    public static void main(String[] args) {
        /*
        Counter counter = new Counter();
        MyThread myThread1 = new MyThread(counter);
        MyThread myThread2 = new MyThread(counter);
        myThread1.start();
        myThread2.start();
        try {
            myThread1.join();
            myThread2.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println(counter.getCount());

         */


        /*
Actually synchronized keyword uses intrinsic lock. each object is having lock and synchronized keyword is using
that intrinsic lock. But we can use the explicit lock to have more control over the things we want to perform.

- So we are having Lock interface. And we have to use any concrete lock implementation class to create an object.

 */


        // locks demonstration was remaining. either go and read from here directly
        // https://engineeringdigest.medium.com/multithreading-in-java-39f34724bbf6
        // or write it afterwards.

        // Moving ahead with reenterantlocks example.

    }
}


/*
Flow would be:-
- Check Synchronization directory 1st (And always wherever Client file is available in any of the directory, pls
check that 1st)

- Then Check ReenterantlockExample
- Then check UnfairLockExample
- Then check ReadWriteLockCounter
- Then check DeadLockExample
- Then check ThreadCommunication
 */
