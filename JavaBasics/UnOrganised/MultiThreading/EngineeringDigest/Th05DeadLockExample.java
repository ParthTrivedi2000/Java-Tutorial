package org.allTopics.EngineeringDigest;

/*

A deadlock occurs in concurrent programming when two or more threads are blocked forever, each waiting for the other
to release a resource. This typically happens when threads hold locks on resources and request additional locks held
by other threads. For example, Thread A holds Lock 1 and waits for Lock 2, while Thread B holds Lock 2 and waits for
Lock 1. Since neither thread can proceed, they remain stuck in a deadlock state. Deadlocks can severely impact system
performance and are challenging to debug and resolve in multi-threaded applications.

 */

class Pen {
    public synchronized void writeWithPenAndPaper(Paper paper) {
        System.out.println(Thread.currentThread().getName() + " is using pen " + this + " and trying to use paper " + paper);
        paper.finishWriting();
    }

    public synchronized void finishWriting() {
        System.out.println(Thread.currentThread().getName() + " finished using pen " + this);
    }
}

class Paper {
    public synchronized void writeWithPaperAndPen(Pen pen) {
        System.out.println(Thread.currentThread().getName() + " is using paper " + this + " and trying to use pen " + pen);
        pen.finishWriting();
    }

    public synchronized void finishWriting() {
        System.out.println(Thread.currentThread().getName() + " finished using paper " + this);
    }
}

class Task1 implements Runnable {
    private Pen pen;
    private Paper paper;

    public Task1(Pen pen, Paper paper) {
        this.pen = pen;
        this.paper = paper;
    }

    @Override
    public void run() {
        pen.writeWithPenAndPaper(paper); // thread1 locks pen and tries to lock paper
    }
}

class Task2 implements Runnable {
    private Pen pen;
    private Paper paper;

    public Task2(Pen pen, Paper paper) {
        this.pen = pen;
        this.paper = paper;
    }

    @Override
    public void run() {
        // //with deadlock situation:-
        // paper.writeWithPaperAndPen(pen);

        // with resolved deadlock situation:-
        synchronized (pen){
            paper.writeWithPaperAndPen(pen); // thread2 locks paper and tries to lock pen
        }
    }
}


class DeadLockExample {
    public static void main(String[] args) {
        Pen pen = new Pen();
        Paper paper = new Paper();

        Thread thread1 = new Thread(new Task1(pen, paper), "Thread-1");
        Thread thread2 = new Thread(new Task2(pen, paper), "Thread-2");

        thread1.start();
        thread2.start();
    }
}


/*

Causes of Deadlock occurrence :-
Deadlock typically occurs when 4 conditions met simultaneously.

How to resolve DeadLock ?
There are multiple strategies to resolve the deadlocks.

- One strategy is, all the threads should acquires lock in consistent order.
it means what?
- means see threads requires locks on the resources. But they are acquiring locks on resources in incorrect way
means not in any sequence. So if we change the way they are acquiring locks on the resource that we change, then
deadlocks can be avoided ryt.

- So to resolve it, see the portion exactly where the threads are acquiring the locks.
in above example if you see, in Task1:- thread acquires lock on pen (bec pen class ki jo method h wo synchronized
h, hence jo bhi object usko call krega uspe thread will acquire intrinsic lock here).
then inside argument we passed paper, and paper ki sari methods bhi synchronized h so we this current thread needs
to acquire lock on paper object as well. but here is the catch. since lock on paper object is already acquired
by some other thread. so it is current thread is waiting for lock to be released by that thread.
But that another thread internally alo needs to have a lock on pen, but pen pe to already current thread ne lock
acquire krke rkha h, but thread 2 is waiting for releasing lock on pen object then only thread2 can acquire
lock on pen and move ahead.
- So basically each thread has acquired lock on resource for which each thread is waiting for one another to release
the lock on the resources to acquire the lock by respective threads. Hence this is the deadlock situation.


Solution :-
- so in above code, inside the Task2 (or any of the task, either Task1 or Task2), we can use synchronized keyword
and we can pass the object which will be required to hold the lock. for example, inside Task2 we can mention in the
run method. so it is saying that acquire lock on pen, then only enter into the block and tries to run
paper.writeWithPaperAndPen(pen) code.
synchronized (pen){
            paper.writeWithPaperAndPen(pen); // thread2 locks paper and tries to lock pen
        }

- This will resolve the deadlock issue. now if you run the code, it will run perfectly fine.

Hope you came to know how to resolve the deadlock. means try to check the code, and see where actually locks
are acquiring and why deadlock occurs, then you can make acquisition of lock in sequence and you are done.







Thread Communication :-
- In a multithreaded environment, threads need to communicate and coordinate with each other to accomplish the task.
- Without proper communication mechanisms, threads might end up inefficient busy-waiting states, leading to wastage
of CPU resources and potential deadlocks.


Problem Without Thread Communication :-
- Actually without proper thread communication, thread continuously needs to check the conditions which actually
wastage of CPU resources.
- For example, there is a Producer thread which producing the data. And there is a consumer thread which is consuming
the data. Now in this case consumer needs to continuously check "hey is there any new data", "hey is there any new data".
But what if when there is new data in the Producer, then producer only tells/ let consumer knows that it got new data.
Then we might saved lot of CPU resources correct since we might be having lots of producers & consumers inside whole
application.

So thread communication can save lot of CPU resources wastage.

There are 3 methods available to enable the Inter-Thread Communication possible.
- wait()
- notify()
- notifyAll()

Above methods can only be called within the synchronized context. it means all the 3 methods can only be called
inside the synchronized method or synchronized block.


Wait() :-
- so what wait() method do is, wait() is telling that, hey thread now release the lock and wait till the time you
get notify or notifyAll by some another threads. means till the moment some another thread call notify/notifyAll,
please release the resource and wait aesa.

Notify() :-
- Wakes up the single thread which is waiting.

NotifyAll():-
- Wakes up all threads which were waiting.

 */